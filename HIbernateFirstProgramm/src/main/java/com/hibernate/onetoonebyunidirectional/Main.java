package com.hibernate.onetoonebyunidirectional;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {

    public static void main(String[] args) {

     
        Configuration cfg = new Configuration();
        cfg.configure("com/hibernate/onetoonebyunidirectional/hibernate-cfg.xml"); 
        cfg.addAnnotatedClass(Question.class);
        cfg.addAnnotatedClass(Answer.class);

        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();

        Transaction tx = session.beginTransaction();

    
        Answer ans = new Answer();
        ans.setAnswer("Hibernate is an ORM framework");

       
        Question ques = new Question();
        ques.setQuestion("What is Hibernate?");
        ques.setAnswer(ans); 

        
        session.save(ques);

        tx.commit();

        session.close();
        factory.close();

        System.out.println("✅ Question & Answer saved successfully!");
    }
}
