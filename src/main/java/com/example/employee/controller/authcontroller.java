package com.example.employee.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.employee.dto.LoginRequest;
import com.example.employee.dto.LoginResponse;
import com.example.employee.dto.RegisterRequest;
import com.example.employee.dto.RegisterResponse;
import com.example.employee.dto.UserNotFoundResponse;
import com.example.employee.entity.User;
import com.example.employee.repository.UserRepo;
import com.example.employee.service.authService;

@RestController
@RequestMapping("/auth")
public class authcontroller {

	@Autowired
	private authService authService;

	@Autowired
	private UserRepo userRepo;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@PostMapping("/register")
	public ResponseEntity<RegisterResponse> register(@Validated @RequestBody RegisterRequest request) {

		RegisterResponse response = authService.register(request);

		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody LoginRequest request) {
		Optional<User> user = userRepo.findByEmail(request.getEmail());

		if (user.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new UserNotFoundResponse("User not found"));
		}
		User u = user.get();

		if (!passwordEncoder.matches(request.getPassword(), u.getPassword())) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new UserNotFoundResponse("password Incorrect!"));
		}

		String token = authService.login(request);
		LoginResponse lr=new LoginResponse();
		lr.setToken(token);
		return ResponseEntity.ok(lr);
	}

}