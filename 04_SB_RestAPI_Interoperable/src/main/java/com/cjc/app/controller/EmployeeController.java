package com.cjc.app.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cjc.app.model.Employee;
import com.cjc.app.model.Employees;
import com.cjc.app.service.EmployeeService;

@RestController
@RequestMapping("/api")
public class EmployeeController {
	
//	@Autowired
//	private EmployeeService employeeService;
	
	//GET http://localhost:9000/api/welcome
	@GetMapping(value = "/welcome", produces = {"application/json","application/xml"} )
	public String getMapping() 
	{
		return "welcome to cjc";
	}
	
	//GET http://localhost:9000/api/getEmployee
	@GetMapping(value = "/getEmployee",
			produces = {"application/xml","application/json"},
			consumes = {"application/json","application/xml"})
	public Employee getEmployee() 
	{
		Employee emp = new Employee(101, "Mahesh", "Java Dev", 45000);
	//	Employee emp = employeeService.getEmployee();
		return emp;
	}
	//http://localhost:9000/api/addEmployee
	@PostMapping("/addEmployee")
	public String addEmployee(@RequestBody Employee emp) 
	{
		System.out.println("Employee id :"+emp.getEid());
		System.out.println("Employee Name :"+emp.getName());
		System.out.println("Employee Designation :"+emp.getDesignation());
		System.out.println("Employee Salary :"+emp.getSalary());
		
		return "Record added Successfully...!";
	}
	//http://localhost:9000/api/getEmployees
	@GetMapping(value = "/getEmployees",
		produces = {"application/json"})
//			consumes = {"application/json","application/xml"} )
	public List<Employee> getAllEmployee()
	{
		Employee emp1 = new Employee(101,"Mahesh","Java Developer",56000);
		Employee emp2 = new Employee(102,"Shourya","Java Developer",66000);
		Employee emp3 = new Employee(103,"Dhruvi","Java Developer",76000);
		Employee emp4 = new Employee(104,"Aadiraj","Java Developer",86000);
		
		List<Employee> empList = new ArrayList<Employee>();
		empList.add(emp1);
		empList.add(emp2);
		empList.add(emp3);
		empList.add(emp4);
		return empList;	
	}
	
	// http://localhost:9000/api/getEmployees-xml
	@GetMapping(value = "getEmployees-xml",
			produces = {"application/xml"})
	public Employees getAllEmployeeXml() 
	{
		Employee emp1 = new Employee(101,"Mahesh","Java Developer",56000);
		Employee emp2 = new Employee(102,"Shourya","Java Developer",66000);
		Employee emp3 = new Employee(103,"Dhruvi","Java Developer",76000);
		Employee emp4 = new Employee(104,"Aadiraj","Java Developer",86000);
		
		List<Employee> empList = new ArrayList<Employee>();
		empList.add(emp1);
		empList.add(emp2);
		empList.add(emp3);
		empList.add(emp4);
		
		Employees employees = new Employees();
		employees.setEmpList(empList);
		return employees;
	}
}
