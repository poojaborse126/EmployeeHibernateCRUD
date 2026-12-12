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


public class SelectColumnwiseHQL {

	private static SessionFactory sessionFactory;
	private static Session session;

	public static void main(String[] args) throws Exception  {
		Configuration cfg = new Configuration().configure();
		SessionFactory sf= cfg.buildSessionFactory();
		Session session = sf.openSession();
		
		Query sqlQuery = session.createQuery("select name,salary from Employee where salary>=50000");
		List<Object[][]> listData = sqlQuery.list();
		
		for(Object rows[] : listData){
			for(Object cols : rows) {
				System.out.println(cols + ", ");
			}
			System.out.println();
		}
		

	}
}
