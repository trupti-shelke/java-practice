package com.onetomany.main;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.hibernate.util.HibernateUtil;
import com.onetomany.entity.Department;
import com.onetomany.entity.Students;

public class Insert {

    public static void main(String[] args) {

        Session session =
                HibernateUtil.getSessionFactory().openSession();

        Transaction tx =
                session.beginTransaction();

        Department d =
                new Department(1, "IT");

        Students s1 =
                new Students(101, "Trupti", d);

        Students s2 =
                new Students(102, "Kranti", d);

        Students s3 =
                new Students(103, "Omprasad", d);

        session.persist(d);

        session.persist(s1);
        session.persist(s2);
        session.persist(s3);

        tx.commit();

        session.close();

        System.out.println("Data Inserted Successfully...");
    }
}