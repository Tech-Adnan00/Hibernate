package com.hibernate.crudwithmethod;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class CudoOperationWithMethod {

	public static void Insert(Scanner sc, SessionFactory factory) {

		Session session = factory.openSession();
		Transaction tx = session.beginTransaction();
		sc.nextLine();
		System.out.println("Enter name ");
		String name = sc.nextLine();
		sc.nextLine();

		System.out.println("Enter address ");
		String address = sc.nextLine();

		Center center = new Center();
		center.setCnt_name(name);
		center.setCnt_address(address);

		System.out.println(center);
		session.save(center);
		tx.commit();
		session.close();
		System.out.println("Data inserted successfully!");

	}
	

	public static void Update(Scanner sc, SessionFactory factory) {
		Session session = factory.openSession();
		Transaction tx = session.beginTransaction();
		
		System.out.println("Enter id to update ");
		int id1=sc.nextInt();
		sc.nextLine();
		Center center = session.get(Center.class, id1);
		if (center!=null) {
			System.out.println("Enter the name ");
			String name1=sc.nextLine();
			System.out.println("Enter the address");
			String addrress1=sc.nextLine();
			
			center.setCnt_address(addrress1);
			center.setCnt_name(name1);
			session.update(center);
			tx.commit();
			System.out.println("✅ Data updated successfully!");
		}
		else {
			   System.out.println("❌ No record found with ID " + id1);
		}
		session.close();
	}
	/*
	 * public static void Delete(Scanner sc, Session session) {
	 * System.out.println("Enter id "); int id = sc.nextInt();
	 * System.out.println("Enter name "); String name = sc.nextLine();
	 * sc.nextLine();
	 * 
	 * 
	 * Center center = new Center(); center.setCnt_name(name);
	 * center.setCnt_address(address); session.update(center); session.save(center);
	 * session.close(); }
	 */
	public static void main(String[] args) {
		Configuration cfg = new Configuration();
		cfg.configure("com/hibernate/crudwithmethod/hibernate-cfg.xml");
		SessionFactory factory = cfg.buildSessionFactory();
		Session session = factory.openSession();

		Scanner sc = new Scanner(System.in);
		int Choice = 0;
		do {
			System.out.println("Enter 1 to insert ");
			System.out.println("Enter 2 to insert ");
			/*
			 * System.out.println("Enter 3 to insert ");
			 * System.out.println("Enter 4 to insert ");
			 * System.out.println("Enter 5 to insert ");
			 * 
			 * 
			 */

			System.out.println("ENter your choice ");
			int choice = sc.nextInt();
			switch (choice) {
			case 1:
				  Insert(sc, factory);
				  break;
			
			case 2: 
			      Update(sc, factory); 
			      break;
			 

			/*
			 * case 3: Delete(); break;
			 */
			}

		} while (Choice != 5);

		factory.close();
		sc.close();

	}

}
