package com.pratice.dao;

import java.util.List;

import com.pratice.connector.ConnectionFactory;
import com.pratice.dto.Employee;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.sql.PreparedStatement;

public class EmployeeDAOImpl implements EmployeeDAO {
   
	//Get All Employees (Retrive)
	public List<Employee> getAllEmployees() {
    ArrayList<Employee> empList = null;
    Connection con = null;
	try {
		con = ConnectionFactory.requestConnection();
		String query = "select * from employee";
		PreparedStatement pstmt = con.prepareStatement(query);
		ResultSet res= pstmt.executeQuery(query);
		empList = new ArrayList<Employee>();
		while(res.next()) {
			int id = res.getInt("emp_id");
			String name = res.getString("emp_name");
			String designation = res.getString("designation");
			int salary = res.getInt("salary");
			
			Employee e = new Employee(id,name,designation,salary);
			empList.add(e);
			
		}
	} catch (ClassNotFoundException | SQLException e) {
		e.printStackTrace();
	}
    return empList;
	}

	//Get Employee By Id
	public Employee getEmployeeById(int id) {
		Connection con = null;
		Employee e = null;
		PreparedStatement pstmt = null;
		ResultSet res = null;
		try {
			con = ConnectionFactory.requestConnection();
			String query = "select * from employee where emp_id = ?";
			pstmt= con.prepareStatement(query);
			pstmt.setInt(1, id);
			res= pstmt.executeQuery();
			res.next();
			e = new Employee(res.getInt("emp_id"),res.getString("emp_name"),res.getString("designation"),res.getInt("salary"));
			
		} catch (ClassNotFoundException | SQLException e2) {
			// TODO Auto-generated catch block
			e2.printStackTrace();
		}
		return e;
	
	}
  
	//Insert 
	public boolean insertEmployee(int id, String name, String designation, int salary) {
		PreparedStatement pstmt = null;
		int insertedRows = 0;
		Connection con = null;
		
		try {
		con= ConnectionFactory.requestConnection();
		String query = "insert into employee (`emp_name`,`designation`,`salary`) values (?,?,?,?)";
		pstmt = con.prepareStatement(query);
		pstmt.setInt(1, id);
		pstmt.setString(2, name);
		pstmt.setString(3, designation);
		pstmt.setInt(4, salary);
		insertedRows = pstmt.executeUpdate();
		
	} catch (ClassNotFoundException | SQLException e) {
		e.printStackTrace();
	}
	if(insertedRows>=1) {
		return true;
	}
	return false;
	}

	
	//Update 
	public boolean updateEmployee(Employee e) {
			PreparedStatement pstmt = null;
			int res = 0;
			Connection con = null;
			try {
				con = ConnectionFactory.requestConnection();
				String query = "update employee set salary = ? where emp_id = ?";
				pstmt = con.prepareStatement(query);
				pstmt.setInt(1, e.getSalary());
				pstmt.setInt(2, e.getId());
				res= pstmt.executeUpdate();
			} catch (ClassNotFoundException | SQLException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		if(res==1) {
			return true;
		}
		return false;
		
		
	}

	//Delete 
	public boolean deleteEmployee(int id) {
		PreparedStatement pstmt = null;
		int res = 0;
		Connection con = null;
		try {
			con = ConnectionFactory.requestConnection();
			String query = "delete from employee where emp_id = ?";
			pstmt =con.prepareStatement(query);
			pstmt.setInt(1, id);
			res = pstmt.executeUpdate();
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		try {
			con.close();
			pstmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		if(res==1) {
			return true;
		}
		return false;
	}	
}
