package com.example.employee.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.employee.dto.EmployeeRequest;
import com.example.employee.dto.EmployeeResponse;
import com.example.employee.entity.Employees;
import com.example.employee.service.EmpService;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

	@Autowired
	private EmpService empService;

	@PostMapping("/add")
	public ResponseEntity<EmployeeResponse> addEmployee(@RequestBody EmployeeRequest request) {

		EmployeeResponse response = empService.addEmployee(request);

		return new ResponseEntity<>(response, HttpStatus.CREATED);
	}

	@GetMapping("/{id}")
	public ResponseEntity<EmployeeResponse> getEmployeeById(@PathVariable Long id) {

		EmployeeResponse response = empService.getEmployeeById(id);

		return ResponseEntity.ok(response);
	}

	@GetMapping("/getAll")
	public ResponseEntity<List<Employees>> getAllEmployees() {

		List<Employees> employees = empService.getAllEmployees();

		return ResponseEntity.ok(employees);
	}

	@PatchMapping("/{id}/salary")
	public ResponseEntity<EmployeeResponse> updateSalary(@PathVariable Long id, @RequestParam Long salary) {

		EmployeeResponse response = empService.updateSalary(id, salary);

		return ResponseEntity.ok(response);
	}

	@GetMapping("/paging")
	public Page<Employees> getEmployees(

			@RequestParam(defaultValue = "0") int page,

			@RequestParam(defaultValue = "5") int size, @RequestParam(defaultValue = "name") String sortBy,

			@RequestParam(defaultValue = "asc") String sortType) {

		return empService.getPagingEmployees(page, size, sortBy, sortType);
	}

	@DeleteMapping("/delete/{id}")
	public String deleteEmp(@PathVariable Long id) {
		empService.delete(id);
		return "record deleted";
	}

}
