package com.manytomany.main;

import java.util.Arrays;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.hibernate.util.HibernateUtil;
import com.manytomany.entity.Course;
import com.manytomany.entity.Studentt;

public class Insert {

    public static void main(String[] args) {

        Session session =
                HibernateUtil.getSessionFactory().openSession();

        Transaction tx =
                session.beginTransaction();

        Course c1 =
                new Course(1, "Java");

        Course c2 =
                new Course(2, "Python");

        Studentt s1 =
                new Studentt(
                        101,
                        "Kranti",
                        Arrays.asList(c1, c2));

        Studentt s2 =
                new Studentt(
                        102,
                        "Rohit",
                        Arrays.asList(c1));

        session.persist(c1);
        session.persist(c2);

        session.persist(s1);
        session.persist(s2);

        tx.commit();
        session.close();

        System.out.println("Data Inserted");
    }
}