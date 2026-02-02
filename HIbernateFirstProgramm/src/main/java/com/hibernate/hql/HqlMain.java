package com.hibernate.hql;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class HqlMain {

    public static void main(String[] args) {

        Configuration cfg = new Configuration();
        cfg.configure("com/hibernate/hql/hibernate-cfg.xml");
        cfg.addAnnotatedClass(Question.class);

        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();

        Transaction tx = session.beginTransaction();

        // 🔹 1. SELECT ALL using HQL
        Query<Question> query = session.createQuery("FROM Question", Question.class);
        List<Question> list = query.list();

        for (Question q : list) {
            System.out.println(q.getId() + " : " + q.getQuestion());
        }

        // 🔹 2. SELECT with WHERE
        Query<Question> query2 = session.createQuery(
                "FROM Question WHERE id = :qid", Question.class);
        query2.setParameter("qid", 1);

        Question q1 = query2.uniqueResult();
        System.out.println("Single Record: " + q1.getQuestion());

        // 3. UPDATE using HQL
        Query updateQuery = session.createQuery(
                "UPDATE Question SET question = :q WHERE id = :id");
        updateQuery.setParameter("q", "What is HQL?");
        updateQuery.setParameter("id", 1);
        int result = updateQuery.executeUpdate();
        System.out.println("Rows Updated: " + result);

        // 4. DELETE using HQL
        Query deleteQuery = session.createQuery(
                "DELETE FROM Question WHERE id = :id");
        deleteQuery.setParameter("id", 3);
        int del = deleteQuery.executeUpdate();
        System.out.println("Rows Deleted: " + del);

        tx.commit();
        session.close();
        factory.close();
    }
}
