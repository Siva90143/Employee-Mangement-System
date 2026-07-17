package com.example.employee.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Table(name="Employees_Data")
@Entity
@Data
public class Employees {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long empId;
	@Column(name = "name")
	private String name;
	@Column(name = "email")
	private String email;
	@Column(name = "department")
	private String department;
	@Column(name = "position")
	private String position;
	@Column(name="salary")
	private Long salary;
	@Column(name="Doj")
	private String doj;
	

}
