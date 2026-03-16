package com.tap;

import java.io.IOException;
import java.io.PrintWriter;

import com.tap.dao.EmployeeDAO;
import com.tap.dao.impl.EmployeeDAOImpl;
import com.tap.model.Employee;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class RegisterServlet extends HttpServlet {
 @Override
 protected void service(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException{
	String name=req.getParameter("name");
	String password=req.getParameter("password");
	int age=Integer.parseInt(req.getParameter("age"));
	String email= req.getParameter("email");
	String phonenumber=req.getParameter("phonenumber");
	Employee employee=new Employee(name,password,age,email,phonenumber);
	EmployeeDAO impl=new EmployeeDAOImpl();
	
			
	int result=impl.addEmployee(employee);
	PrintWriter out=res.getWriter();
	if(result==1) {
		out.println("Hi ,"+name+ " Registration  is Sucessful.");

	}else {
		out.println("Hi ,"+name+ " Sorry, your Registration was unsucessful.");
	}
 }
}
