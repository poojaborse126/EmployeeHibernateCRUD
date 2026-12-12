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

public class SelectColumnwiseSQL {

	private static SessionFactory sessionFactory;
	private static Session session;

	public static void main(String[] args) {
		Configuration cfg = new Configuration().configure();
		SessionFactory sf= cfg.buildSessionFactory();
		Session session = sf.openSession();
		
		Criteria cri = session.createCriteria(Employee.class);
		ProjectionList plist = Projections.projectionList().
				add(Projections.property("name")).
				add(Projections.property("salary"));
		List<Object[][]> listData = cri.setProjection(plist).list();
		
		for(Object rows[] : listData){
			for(Object cols : rows) {
				System.out.println(cols + ", ");
			}
			System.out.println();
		}
		

	}
}
