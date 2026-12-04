package com.onetoone.main;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.hibernate.util.HibernateUtil;
import com.onetoone.entity.Aadhaar;
import com.onetoone.entity.Student;

public class Insert {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Transaction tx = session.beginTransaction();

        Aadhaar d = new Aadhaar(4, "323456719");
        

        Student s = new Student(104, "Kranti", d);

        session.persist(d);
        session.persist(s);

        tx.commit();

        session.close();

        System.out.println("Data Inserted Successfully...");
    }
}