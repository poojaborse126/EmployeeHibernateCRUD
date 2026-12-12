package com.test;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

import org.hibernate.annotations.Table;

@Entity
//@Table(name="employee")
public class Employee {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int eid;
	
	String name;
	String Role;
	double salary;
	
	public Employee() {
		
	}
	public Employee(String name, String role, double salary) {
		//eid - auto increment
		this.name = name;
		Role = role;
		this.salary = salary;
	}

	public Employee(int eid, String name, String role, double salary) {
		
		this.eid = eid;
		this.name = name;
		Role = role;
		this.salary = salary;
	}

	public int getEid() {
		return eid;
	}

	public void setEid(int eid) {
		this.eid = eid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getRole() {
		return Role;
	}

	public void setRole(String role) {
		Role = role;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}
	@Override
	public String toString() {
		return "Employee [eid=" + eid + ", name=" + name + ", Role=" + Role + ", salary=" + salary + "]";
	}
	
	
}
