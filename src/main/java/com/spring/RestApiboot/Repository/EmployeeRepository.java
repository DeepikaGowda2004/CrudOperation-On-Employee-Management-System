package com.spring.RestApiboot.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spring.RestApiboot.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

	boolean existsByMobileOrEmail(Long mobile, String email);

	List<Employee> findByDepartment(String dept);

	Optional<Employee> findByEmail(String email);

}
