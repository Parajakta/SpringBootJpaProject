package com.springjpa.empcontroller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springjpa.empserviceintr.EmployeeServiceIntr;
import com.springjpa.model.Employee;

@RestController
@RequestMapping(value = "employee")
public class Employeecontroller
{
	@Autowired
	private EmployeeServiceIntr employeeserice;

	public EmployeeServiceIntr getEmployeeserice() {
		return employeeserice;
	}

	public void setEmployeeserice(EmployeeServiceIntr employeeserice) {
		this.employeeserice = employeeserice;
	}
	
	@PostMapping("/save")
	public Employee saveEmpCntrl(@RequestBody Employee employee)
	{
		return employeeserice.saveEmployee(employee);
		
	}
	
	@GetMapping("/all")
	public List<Employee> getAllListCntrl()
	{
		return employeeserice.getAllEmpList();
		
	}
	
	@GetMapping("/{id}")
	public Employee getSingleEmp(@PathVariable (value = "id") Long id)
	{
		return employeeserice.getSingleEmp(id);
		
	}
	
	@DeleteMapping("/{id}")
	public void deleteEmpCntrl(@PathVariable (value = "id") long id)
	{
		employeeserice.deleteEmp(id);
		
	}
	
	@PutMapping("/{id}")
	public Employee updateEmpCntrl(@PathVariable (value = "id") long id,@RequestBody Employee emp)
	{
		
		
		
		return employeeserice.updateEmpl(id, emp);
		
	}
	

}
