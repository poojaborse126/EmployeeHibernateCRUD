package com.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class InsertData {

	public static void main(String[] args) {
		Configuration cfg = new Configuration().configure();
		System.out.println("1.Hibernate Configuration");
		
		//Connection--->Session Factory
		SessionFactory sf = cfg.buildSessionFactory();
		
		Session session = sf.openSession();
		Transaction transaction = session.beginTransaction();
		
		Employee e1 = new Employee("Aaru","Doctor",77000.00);
		session.save(e1);  ///insert emp
		transaction .commit();
		
		System.out.println("Data added Successfully...");
		
	}
}
