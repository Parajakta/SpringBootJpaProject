package com.springjpa.empserviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springjpa.empserviceintr.EmployeeServiceIntr;
import com.springjpa.model.Employee;
import com.springjpa.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeServiceIntr
{
	@Autowired
	private EmployeeRepository employeerepository;

	public EmployeeRepository getEmployeerepository() {
		return employeerepository;
	}

	public void setEmployeerepository(EmployeeRepository employeerepository) {
		this.employeerepository = employeerepository;
	}

	@Override
	public Employee saveEmployee(Employee employee)
	{
		
		return employeerepository.save(employee);
	}

	@Override
	public List<Employee> getAllEmpList()
	{
		return employeerepository.findAll();
	}

	@Override
	public Employee getSingleEmp(long id)
	{
		return employeerepository.findById(id).orElse(null);
	}

	@Override
	public void deleteEmp(long id) {
		
		employeerepository.deleteById(id);
		
	}

	@Override
	public Employee updateEmpl(long id, Employee employee)
	{
		Employee emp=employeerepository.findById(id).orElse(null);
	//	emp.setId(employee.getId());
		emp.setName(employee.getName());
		emp.setCity(employee.getCity());
		emp.setSalary(employee.getSalary());
		return employeerepository.save(emp);
	}
	
	
	

}
