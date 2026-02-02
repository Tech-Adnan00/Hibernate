package com.hibernate.onetoonebydirectional;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


public class Main {
	public static void main(String[] args) {
		Configuration cfg = new Configuration();
		cfg.configure("com/hibernate/onetoonebydirectional/hibernate-cfg.xml");
		SessionFactory factory = cfg.buildSessionFactory();
		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();

		Person person = new Person();
		person.setPerson_name("Moiez");
		person.setPerson_address("Mumbai");

		Passport passport = new Passport();
		passport.setPs_valid("3 september 2050");
		passport.setPs_type("10 countries");

		passport.setPerson(person);
		person.setPassport(passport);
		session.save(person);

		Person person2 = session.get(Person.class, 1);
		System.out.println(person2);
		System.out.println(person2.getPassport());
		
		System.out.println("Successful");

		transaction.commit();
		factory.close();
		session.close();

	}
}
