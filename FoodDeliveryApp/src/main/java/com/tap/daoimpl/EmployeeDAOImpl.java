package com.tap.dao.impl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.tap.dao.EmployeeDAO;
import com.tap.model.Employee;


public class EmployeeDAOImpl implements EmployeeDAO {
	 static final String url="jdbc:mysql://localhost:3306/register";
	 static final String username="root";
	 static final String password="meghana@2026";
	 private static final String INSERT_EMPLOYEE="INSERT INTO employee(name,password,age,email,phonenumber)"+"values(?,?,?,?,?)";
	@Override
	public int addEmployee(Employee employee) {
		int res=0;
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection connection=DriverManager.getConnection(url,username,password);
		PreparedStatement pstmt=connection.prepareStatement(INSERT_EMPLOYEE);
		pstmt.setString(1, employee.getName());
		pstmt.setString(2, employee.getPassword());
		pstmt.setInt(3, employee.getAge());
		pstmt.setString(4, employee.getEmail());
		pstmt.setString(5, employee.getPhonenumber());
		 res=pstmt.executeUpdate();

	}catch(ClassNotFoundException e) {
		e.printStackTrace();
	}catch(SQLException e) {
		e.printStackTrace();
	}
	return res;
	
	
	}

}
