package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Employee;
import com.example.demo.Repository.EmployeeRepo;



@Service
public class EmployeeServiceImpl implements  EmployeeService{

	@Autowired
	EmployeeRepo Repo;
	
	@Override
	public String addEmployee(Employee e) {
		Repo.save(e);
		return "employee Added";
	}

	@Override
	public Employee getEmployee(int eId) {
		
		return Repo.findById(eId).get();
	}

	@Override
	public List<Employee> getAllEmployee() {
		
		return Repo.findAll();
	}

	@Override
	public void deleteEmployee(int eId) {
		Repo.deleteById(eId);
	}

	@Override
	public void deleteAllEmployee() {
		Repo.deleteAll();
	}
	
	

}
