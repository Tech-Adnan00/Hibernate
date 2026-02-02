package com.hibernate.manytomany;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {
  public static void main(String[] args) {
	Configuration cfg =new Configuration();
	cfg.configure("com/hibernate/manytomany/hibernate-cfg.xml");
	
	SessionFactory factory=cfg.buildSessionFactory();
    Session session = factory.openSession();
    Transaction transaction = session.beginTransaction();
    Emp e1=new Emp();
   // e1.setE_id(2);
    e1.setE_name("Moiez");
    
    Emp e2=new Emp();
   // e2.setE_id(4);
    e2.setE_name("Aadil");
    
   Project p1=new Project();
  // p1.setP_id(385);
   p1.setP_name("Hotel Mangement");
   
   Project p2= new Project();
   // p2.setP_id(375);
    p2.setP_name("chatbot");
    
    
    List<Emp> list1=new ArrayList<Emp>();
    list1.add(e1);
    list1.add(e2);
    
    List<Project>list2=new ArrayList<Project>();
    list2.add(p1);
    list2.add(p2);
    
    e1.setProjects(list2);
    p2.setEmps(list1);
    
   
    session.save(e1);
    session.save(e2);
    session.save(p1);
    session.save(p2);
    
    
    transaction.commit();
    factory.close();
    session.close();
    
    System.out.println("Save ................................................");
	
	
}
}
