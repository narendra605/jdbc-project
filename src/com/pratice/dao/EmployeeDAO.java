package com.pratice.dao;
import java.util.List;

import com.pratice.dto.Employee;


public interface EmployeeDAO {
  
	List<Employee> getAllEmployees();
	
	Employee getEmployeeById(int id);
	
	boolean insertEmployee(int id,String name,String designation,int salary);
	
	boolean updateEmployee(Employee e);
	
	boolean deleteEmployee(int id);
}
