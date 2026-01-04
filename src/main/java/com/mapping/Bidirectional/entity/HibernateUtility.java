package com.mapping.Bidirectional.entity;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtility {

	private HibernateUtility(){
		
	}
	
	private static SessionFactory sessionfactory;
	
	
	public static SessionFactory getSessionFactory() {
		 
		 if(sessionfactory ==null){
			 sessionfactory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
		 }
		
		return sessionfactory;
	}
	
	
	
}
