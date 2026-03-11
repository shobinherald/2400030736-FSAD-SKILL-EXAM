package com.klef.fsad.exam;

import java.util.Date;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.sun.tools.javac.api.DiagnosticFormatter.Configuration;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        Project p = new Project();
        p.setName("Library Management");
        p.setDescription("College Library System");
        p.setDate(new Date());
        p.setStatus("Completed");

        session.save(p);

        tx.commit();

        System.out.println("Record Inserted Successfully");

        Project proj = session.get(Project.class,1);

        System.out.println("ID : "+proj.getId());
        System.out.println("Name : "+proj.getName());
        System.out.println("Description : "+proj.getDescription());
        System.out.println("Date : "+proj.getDate());
        System.out.println("Status : "+proj.getStatus());

        session.close();
        sf.close();
    }
}