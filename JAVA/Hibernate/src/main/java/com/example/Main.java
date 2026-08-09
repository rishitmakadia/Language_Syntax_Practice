package com.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.lang.module.Configuration;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.setId(2);
        s1.setName("Jack Ma");
        s1.setAge(33);

        Student s3 = new Student();
        s3.setId(2);
        s3.setName("Uski Ma");
        s3.setAge(31);

        // we need session to conn java with db
        org.hibernate.cfg.Configuration config = new org.hibernate.cfg.Configuration();
        config.addAnnotatedClass(com.example.Student.class);
        config.configure("hibernate.cfg.xml");
        // both are interface
        SessionFactory factory = config.buildSessionFactory();
        Session session = factory.openSession();

        Transaction tx = session.beginTransaction();

//        session.persist(s1); // store data
        // get
//        Student s2 = (Student) session.get(Student.class, 1);
//        System.out.println(s2);
        // update
//        session.merge(s3);

        // delete
        Student s4 = session.find(Student.class, 2);
        session.remove(s4);

        tx.commit();
        session.close();
        factory.close();
    }
}