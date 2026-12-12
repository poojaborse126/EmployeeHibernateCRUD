package com.test;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.Restrictions;

public class SelectAllDataRowFilter {

	private static SessionFactory sessionFactory;
	private static Session session;

	public static void main(String[] args) {
		Configuration cfg = new Configuration().configure();
		SessionFactory sf= cfg.buildSessionFactory();
		Session session = sf.openSession();
		
		Criteria cri = session.createCriteria(Employee.class);
		cri.add(Restrictions.like("name", "p%"));
		List<Employee> resultList = cri.list();

		System.out.println("All Employee Details:");
		resultList.forEach(System.out::println);
	}
}
