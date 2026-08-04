package com.springjpa.empserviceintr;

import java.util.List;

import com.springjpa.model.Employee;

public interface EmployeeServiceIntr
{
	public Employee saveEmployee(Employee employee);
	public List<Employee> getAllEmpList();
	public Employee getSingleEmp(long id);
	public void deleteEmp(long id);
	public Employee updateEmpl(long id,Employee employee);
	
}
