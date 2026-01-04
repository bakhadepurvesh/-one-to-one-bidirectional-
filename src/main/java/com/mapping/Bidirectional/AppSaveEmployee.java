package com.mapping.Bidirectional;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.mapping.Bidirectional.entity.Employee;
import com.mapping.Bidirectional.entity.HibernateUtility;
import com.mapping.Bidirectional.entity.Passport;

public class AppSaveEmployee {
	public static void main(String[] args) {
		
		SessionFactory factory = HibernateUtility.getSessionFactory();
		Session session = factory.openSession();
		Transaction tran = session.beginTransaction();
		
		Passport pass = new Passport();
		pass.setPassportNum("bwsfnu");
		
		Employee emp = new Employee();
		emp.setName("raj");
		emp.setPassport(pass);
		
		
		session.persist(pass);
		session.persist(emp);
		tran.commit();
		session.close();

	}
}
