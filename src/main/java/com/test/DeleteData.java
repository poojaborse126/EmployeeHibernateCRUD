package com.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class DeleteData {
	public static void main(String[] args) {
		Configuration cfg = new Configuration().configure();
		System.out.println("1.Hibernate Configuration");
		
		//Connection--->Session Factory
		SessionFactory sf = cfg.buildSessionFactory();
		
		Session session = sf.openSession();
		Transaction transaction = session.beginTransaction();

		Employee emp = session.get(Employee.class, 4);
		if (emp  != null) {
		session.delete(emp);

		transaction.commit();
		System.out.println("Data Deleted Successfully...");

		}else {
			transaction.rollback();
			System.out.println("Employee not found");
		}
		
	}
}
