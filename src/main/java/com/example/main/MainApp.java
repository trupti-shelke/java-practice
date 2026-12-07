package com.example.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.example.Product;

public class MainApp {

    public static void main(String[] args) {

        SessionFactory factory =
                new Configuration()
                .configure()
                .buildSessionFactory();

        // Insert Data

        Session setupSession = factory.openSession();

        Transaction tx =
                setupSession.beginTransaction();

        Product productObj = new Product();

        productObj.setId(2);
        productObj.setName("Hibernate Demo");

        setupSession.persist(
                new Product(1,"Wireless Mouse"));

        setupSession.persist(productObj);

        tx.commit();

        setupSession.close();

        System.out.println("\n--- SESSION 1 ---");

        Session session1 =
                factory.openSession();

        Product p1 =
                session1.get(Product.class,1);

        System.out.println(
                "Session1 : " + p1.getName());

        session1.close();

        System.out.println("\n--- SESSION 2 ---");

        Session session2 =
                factory.openSession();

        Product p2 =
                session2.get(Product.class,1);

        System.out.println(
                "Session2 : " + p2.getName());

        session2.close();

        System.out.println("\n--- SESSION 3 ---");

        Session session3 =
                factory.openSession();

        Product p3 =
                session3.get(Product.class,2);

        System.out.println(
                "Session3 : " + p3.getName());

        session3.close();

        factory.close();
    }
}