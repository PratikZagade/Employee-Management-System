package com.example.demo.service;

import java.util.List;

import com.example.demo.Entity.Employee;

public interface EmployeeService {
	public String addEmployee(Employee e);
	public Employee getEmployee(int eId);
	public List<Employee> getAllEmployee();
	public void deleteEmployee(int eId);
	public void deleteAllEmployee();
}
