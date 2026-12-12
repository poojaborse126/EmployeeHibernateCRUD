package com.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class UpdateData {

	public static void main(String[] args) {
		Configuration cfg = new Configuration().configure();
		System.out.println("1.Hibernate Configuration");

		// Connection--->Session Factory
		SessionFactory sf = cfg.buildSessionFactory();

		Session session = sf.openSession();
		Transaction transaction = session.beginTransaction();
		Employee emp = session.get(Employee.class, 5);

		System.out.println("Details...");
		System.out.println(emp);
		if (emp != null) {
			emp.setName("Neha");
			emp.setSalary(75000.00);
			session.saveOrUpdate(emp); /// insert emp
			transaction.commit();
			System.out.println("Data Updated Successfully...");
		}else {
		    transaction.rollback();

			System.out.println("Employee not found");
		}

	}
}
