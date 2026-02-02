package com.hibernate.embeddable;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {
	public static void main(String[] args) {
		Configuration configuration =new Configuration();
		configuration.configure("com/hibernate/embeddable/hibernate-cfg.xml");
		
		SessionFactory factory=configuration.buildSessionFactory();
		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();
		
		Studentsss student=new Studentsss();
		student.setName("Adnan");
		
		Certificate certificate =new Certificate();
		certificate.setCourse("Bca");
		certificate.setDuration("3Years");
		
		student.setCerti(certificate);
		session.save(student);

		
		transaction.commit();
		factory.close();
		session.close();
		
		System.out.println("Successful Add table ");
		
	}

}
