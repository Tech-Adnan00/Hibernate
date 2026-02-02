package com.hibernate.crudbyswitchcase;

import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


public class CrudOperation {
    public static void main(String[] args) {
        Configuration cfg = new Configuration();
        cfg.configure("com/hibernate/crudbyswitchcase/hibernate-cfg.xml");

        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("===== Hibernate CRUD Menu =====");
            System.out.println("1. Insert");
            System.out.println("2. Update");
            System.out.println("3. Delete");
            System.out.println("4. Fetch");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("=== Insert User ===");
                    System.out.print("Enter id: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter city: ");
                    String city = sc.nextLine();

                    Transaction tx = session.beginTransaction();
                    User user = new User();
                    user.setId(id);
                    user.setName(name);
                    user.setCity(city);
                    session.save(user);
                    tx.commit();

                    System.out.println("User Inserted Successfully: " + user);
                    break;

                case 2:
                    System.out.println("=== Update User ===");
                    System.out.print("Enter id: ");
                    int id1 = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter name: ");
                    String name1 = sc.nextLine();

                    System.out.print("Enter city: ");
                    String city1 = sc.nextLine();

                    Transaction tx1 = session.beginTransaction();
                    User user1 = session.get(User.class, id1);
                    if (user1 != null) {
                        user1.setName(name1);
                        user1.setCity(city1);
                        session.update(user1);
                        tx1.commit();
                        System.out.println("User Updated Successfully: " + user1);
                    } else {
                        System.out.println("User not found with id: " + id1);
                       
                    }
                    break;

                case 3:
                    System.out.println("=== Delete User ===");
                    System.out.print("Enter id: ");
                    int id2 = sc.nextInt();

                    Transaction tx2 = session.beginTransaction();
                    User user2 = session.get(User.class, id2);
                    if (user2 != null) {
                        session.delete(user2);
                        tx2.commit();
                        System.out.println("User Deleted Successfully");
                    } else {
                        System.out.println("User not found with id: " + id2);
                       
                    }
                    break;

                case 4:
                    System.out.println("=== Fetch User ===");
                    System.out.print("Enter id: ");
                    int id3 = sc.nextInt();
                    User user3 = session.get(User.class, id3);
                    if (user3 != null) {
                        System.out.println("User Found: " + user3);
                    } else {
                        System.out.println("User not found with id: " + id3);
                    }
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
                    break;
            }
        } while (choice != 5);

        session.close();
        factory.close();
        sc.close();
    }
}
