
package com.tap.model;

public class Employee {
	
	private String name;
	private String password;
	private int age;
	private String email;
	private String phonenumber;
	
	

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhonenumber() {
		return phonenumber;
	}

	public void setPhonenumber(String phonenumber) {
		this.phonenumber = phonenumber;
	}

	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Employee(String name, String password, int age, String email, String phonenumber) {
		super();
		this.name = name;
		this.password = password;
		this.age = age;
		this.email = email;
		this.phonenumber = phonenumber;
	}
	
	@Override
	public String toString() {
		return "Employee [name=" + name + ", password=" + password + ", age=" + age + ", email=" + email
				+ ", phonenumber=" + phonenumber + "]";
	}
	
	

}
