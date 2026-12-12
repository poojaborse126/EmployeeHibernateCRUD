package com.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class CRUDOperations {
	static Configuration cfg = new Configuration().configure();

	static SessionFactory sf = cfg.buildSessionFactory();

	public static void insertEmployee() {

		Session session = sf.openSession();
		Transaction transaction = session.beginTransaction();

		Employee e1 = new Employee("Ravi", "Developer", 50000.00);
		session.save(e1); /// insert emp
		transaction.commit();
		System.out.println("Data added Successfully...");
		session.close();
	}

	public static void updateEmployee() {

		Session session = sf.openSession();

		Employee emp = session.get(Employee.class, 1);
		Transaction transaction = session.beginTransaction();

		System.out.println("Details...");
		System.out.println(emp);

		emp.setName("Prajakta");
		emp.setSalary(45000.00);
		session.saveOrUpdate(emp); /// insert emp
		transaction.commit();
		
		System.out.println("Data Updated Successfully...");
		session.close();
	}

	public static void deleteEmployee() {

		Session session = sf.openSession();

		Employee emp = session.get(Employee.class, 5);
		if(emp != null) {
			session.beginTransaction();

			session.delete(emp);

			session.getTransaction().commit();
			System.out.println("Data Deleted Successfully...");
			
		}else {
	        System.out.println("Employee Not Found...");
		}
		session.close();
	}

	public static void selectEmployee() {

		Session session = sf.openSession();

		Employee emp = session.get(Employee.class, 1);

		System.out.println("Details...");
		System.out.println(emp);
		session.close();
	}

	public static void main(String[] args) {
		CRUDOperations co = new CRUDOperations();
		co.insertEmployee();
		co.selectEmployee();
		co.updateEmployee();
		co.deleteEmployee();
		sf.close();
	}
}
