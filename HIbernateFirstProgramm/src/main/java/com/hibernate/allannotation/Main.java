package com.hibernate.allannotation;

import java.util.Date;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {
	public static void main(String[] args) {
		Configuration cfg = new Configuration();
		cfg.configure("com/hibernate/allannotation/hibernate-cfg.xml");
		SessionFactory factory = cfg.buildSessionFactory();
		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();

		Address address = new Address();
		address.setStreet("Jamda");
		address.setCity("Basti");
		address.setIsopen(true);
		address.setX(23.432);
		address.setDate(new Date());
		session.persist(address);
		transaction.commit();
		session.close();
		factory.close();

	}
}
