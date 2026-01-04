package com.mapping.Bidirectional;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.mapping.Bidirectional.entity.Employee;
import com.mapping.Bidirectional.entity.HibernateUtility;
import com.mapping.Bidirectional.entity.Passport;
// not possible
public class AppSavePassport {

	public static void main(String[] args) {
		
		SessionFactory factory = HibernateUtility.getSessionFactory();
		Session session = factory.openSession();
		Transaction tran = session.beginTransaction();
		
		//this is not going to work ->
		//because, we are injecting employee in passport and saving passport here
		// but relation data/relation column is available in employee table 
		//so we alwasy need to inject passport in employee.
		
		// you need to save employee i.e. a table which is holding relation column(passport_id)
		
		Employee emps = new Employee();
		emps.setName("Vinay");
//		emps.setPassport(port);   // this follow but Twist aala aahe
		
		Passport port = new Passport();
		port.setPassportNum("abcdefg");
		port.setEmployee(emps);

		session.persist(port);
		session.persist(emps);
		
		tran.commit();
		session.close();

	}
}
