package com.example.employee.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.employee.dto.EmployeeRequest;
import com.example.employee.dto.EmployeeResponse;
import com.example.employee.entity.Employees;
import com.example.employee.repository.EmpRepo;

@Service
public class EmpService {
	
	@Autowired
	EmpRepo empRepo;

	public EmployeeResponse addEmployee(EmployeeRequest request) {

        if (empRepo.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Employee already exists");
        }

        Employees employee = new Employees();

        employee.setName(request.getName());
        employee.setEmail(request.getEmail());
        employee.setDepartment(request.getDepartment());
        employee.setPosition(request.getPosition());
        employee.setSalary(request.getSalary());
        employee.setDoj(request.getDoj());

        Employees savedEmployee = empRepo.save(employee);
        
        return new EmployeeResponse(
                savedEmployee.getEmpId(),
                savedEmployee.getName(),
                savedEmployee.getEmail(),
                savedEmployee.getDepartment(),
                savedEmployee.getPosition(),
                savedEmployee.getSalary(),
                savedEmployee.getDoj());
	}
	
	public EmployeeResponse getEmployeeById(Long id) {

        Employees employee = empRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee Not Found"));

        return new EmployeeResponse(
                employee.getEmpId(),
                employee.getName(),
                employee.getEmail(),
                employee.getDepartment(),
                employee.getPosition(),
                employee.getSalary(),
                employee.getDoj());
    }

	    public Page<Employees> getPagingEmployees(int page, int size,String sortBy, String sortType) {
	    	
	    	Sort sort=sortType.equalsIgnoreCase("asc")? Sort.by(sortBy).ascending()
	                : Sort.by(sortBy).descending();

	        PageRequest pageable = PageRequest.of(page, size,sort);

	        return empRepo.findAll(pageable);
	    }

		public void delete(Long id) {
			if (!empRepo.existsById(id)) {
		        throw new RuntimeException("Employee Not Found");
		    }

			empRepo.deleteById(id);
			
		}

		public List<Employees> getAllEmployees() {

		    return empRepo.findAll();

		}

		public EmployeeResponse updateSalary(Long id, Long salary) {

		    Employees employee = empRepo.findById(id)
		            .orElseThrow(() -> new RuntimeException("Employee Not Found"));

		    employee.setSalary(salary);

		    Employees updatedEmployee = empRepo.save(employee);

		    return new EmployeeResponse(
		            updatedEmployee.getEmpId(),
		            updatedEmployee.getName(),
		            updatedEmployee.getEmail(),
		            updatedEmployee.getDepartment(),
		            updatedEmployee.getPosition(),
		            updatedEmployee.getSalary(),
		            updatedEmployee.getDoj());
		}
}
