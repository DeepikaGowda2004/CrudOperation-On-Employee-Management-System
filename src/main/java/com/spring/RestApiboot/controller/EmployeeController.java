package com.spring.RestApiboot.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.spring.RestApiboot.Dto.ResponseDto;
import com.spring.RestApiboot.Repository.EmployeeRepository;
import com.spring.RestApiboot.Service.EmployeeService;
import com.spring.RestApiboot.entity.Employee;
import com.spring.RestApiboot.exception.DataExistsException;
import com.spring.RestApiboot.exception.DataNotFoundException;

import io.swagger.v3.oas.annotations.Operation;


@RestController
@RequestMapping("/api/v1")
public class EmployeeController {
	
  @Autowired
  EmployeeService service;
	
	@PostMapping("/employee")
	@Operation(summary="Save a Record")
	@ResponseStatus(value= HttpStatus.CREATED)
	public ResponseDto save(@RequestBody Employee employee) {
		return service.save(employee);
		
	
	}
	
	@GetMapping("/employee")
	@Operation(summary="Fetch Records")
	@ResponseStatus(value= HttpStatus.OK)
	public ResponseDto fetchAll() {
		return service.fetchAll();
		
	}
	
	@GetMapping("/employee/{id}")
	@Operation(summary="Fetch Record By Id")
	@ResponseStatus(value= HttpStatus.OK)
	public ResponseDto fetchById(@PathVariable Integer id) {
		return service.fetchById(id);
		
	}
	
	@GetMapping("/employee/department/{dept}")
	@Operation(summary="Fetch Record By Departmnet")
	@ResponseStatus(value= HttpStatus.OK)
	public ResponseDto fetchByDept(@PathVariable String dept) {
		return service.fetchByDept(dept);
		
	}
	
	@GetMapping("/employee/email/{email}")
	@Operation(summary="Fetch Record By Email")
	@ResponseStatus(value= HttpStatus.OK)
	public ResponseDto fetchByEmail(@PathVariable String email) {
		return service.fetchByEmail(email);
		
	}
	
	@DeleteMapping("/employee/{id}")
	@Operation(summary="Delete Record By Id")
	@ResponseStatus(value= HttpStatus.NO_CONTENT)
	public void deleteById(@PathVariable Integer id) {
		service.deleteById(id);
		
	}
	
	@PutMapping("/employee/{id}")
	@Operation(summary="Update Record Compleletly")
	@ResponseStatus(value= HttpStatus.OK)
	public ResponseDto updateComplete(@PathVariable Integer id, @RequestBody Employee employee) {
		return service.updateCompletly(id,employee);
	}
	
	@PatchMapping("/employee/{id}")
	@Operation(summary="Update Record partially")
	@ResponseStatus(value= HttpStatus.OK)
	public ResponseDto updatePartially(@PathVariable Integer id,@RequestBody Employee employee) {
		return service.updatePartially(id, employee);
		
	}
	
		
	
	
	
	
	
	
	 

	
	

}
