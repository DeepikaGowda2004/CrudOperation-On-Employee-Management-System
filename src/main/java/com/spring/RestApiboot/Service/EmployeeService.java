package com.spring.RestApiboot.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.RestApiboot.Dto.ResponseDto;
import com.spring.RestApiboot.Repository.EmployeeRepository;
import com.spring.RestApiboot.entity.Employee;
import com.spring.RestApiboot.exception.DataExistsException;
import com.spring.RestApiboot.exception.DataNotFoundException;

@Service
public class EmployeeService {
	
	
	@Autowired
	EmployeeRepository repository;
	
	public ResponseDto save(Employee employee) {
		if(repository.existsByMobileOrEmail(employee.getMobile(),employee.getEmail()))
			throw new DataExistsException("Email or Mobile Already exists");
		repository.save(employee);
		return new ResponseDto("Data Added Success",employee);
	}
   public ResponseDto fetchAll() {
	   List<Employee> employees=repository.findAll();
		if(employees.isEmpty())
			throw new DataNotFoundException("No Data Present");
		else
			return new ResponseDto("Data Found",employees);
   }
   public ResponseDto fetchById(Integer id) {
	Employee employee =repository.findById(id).orElseThrow(()-> new DataNotFoundException("No record Found with id: "+id));
	return new ResponseDto("Data Found",employee);
   }
   public ResponseDto fetchByDept(String dept) {
	List<Employee> employees=repository.findByDepartment(dept);
	if(employees.isEmpty())
		throw new DataNotFoundException("No Data Present with Department:"+dept);
	else
		return new ResponseDto("Data Found",employees);
   }
   public ResponseDto fetchByEmail(String email) {
	   Employee employee =repository.findByEmail(email).orElseThrow(()-> new DataNotFoundException("No record Found with email: "+email));
		return new ResponseDto("Data Found",employee);
	
   }
  
   public void deleteById(Integer id) {
	   repository.findById(id).orElseThrow(()-> new DataNotFoundException("No record Found with id: "+id));
	   repository.deleteById(id);
	
	
   }
   public ResponseDto updateCompletly(Integer id, Employee employee) {

	   repository.findById(id).orElseThrow(()-> new DataNotFoundException("No record Found with id: "+id));
	   employee.setId(id);
	   repository.save(employee);
	   return new ResponseDto("data Updated Success",employee);
	
   }
   public ResponseDto updatePartially(Integer id, Employee employee) {

	   Employee exEmployee=repository.findById(id).orElseThrow(()-> new DataNotFoundException("No record Found with id: "+id));
	   exEmployee.setDepartment( employee.getDepartment()==null?exEmployee.getDepartment():employee.getDepartment() );
	   exEmployee.setEmail( employee.getEmail()==null?exEmployee.getEmail():employee.getEmail() );
	   exEmployee.setMobile( employee.getMobile()==null?exEmployee.getMobile():employee.getMobile() );
	   exEmployee.setName( employee.getName()==null?exEmployee.getName():employee.getName() );
	   exEmployee.setSalary( employee.getSalary()==null?exEmployee.getSalary():employee.getSalary() );
	   
	   repository.save(exEmployee);
	   
	   return new ResponseDto("data Updated Success",exEmployee);
	   
   }
  
	
   }
   

