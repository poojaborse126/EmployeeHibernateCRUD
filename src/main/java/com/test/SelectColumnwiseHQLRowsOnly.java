package com.test;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.Projection;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.query.Query;


public class SelectColumnwiseHQLRowsOnly {

	private static SessionFactory sessionFactory;
	private static Session session;

	public static void main(String[] args) throws Exception  {
		Configuration cfg = new Configuration().configure();
		SessionFactory sf= cfg.buildSessionFactory();
		Session session = sf.openSession();
		
		Query sqlQuery = session.createQuery("from Employee where salary>=50000");
		List<Employee> listData = sqlQuery.list();
		
		listData.forEach(System.out::println);

	}
}
