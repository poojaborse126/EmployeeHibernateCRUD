package com.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class SelectData {

	public static void main(String[] args) {
		Configuration cfg = new Configuration().configure();
		System.out.println("1.Hibernate Configuration");
		
		//Connection--->Session Factory
		SessionFactory sf = cfg.buildSessionFactory();
		
		Session session = sf.openSession();
		
		Employee emp = session.get(Employee.class, 1);
		
		System.out.println("Details...");
		System.out.println(emp);
		
	}
}
