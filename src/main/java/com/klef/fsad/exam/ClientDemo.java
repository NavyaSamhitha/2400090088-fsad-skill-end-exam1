package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        SessionFactory sf = new Configuration()
                .configure()
                .addAnnotatedClass(Shipment.class)
                .buildSessionFactory();

        Session session = sf.openSession();

        // INSERT
        Transaction tx = session.beginTransaction();

        Shipment s = new Shipment("Parcel", new Date(), "Delivered");
        session.persist(s);

        tx.commit();
        System.out.println("Inserted");

        // DELETE using HQL
        session.beginTransaction();

        Query<?> q = session.createQuery("delete from Shipment where id = :id");
        q.setParameter("id", s.getId());

        int res = q.executeUpdate();

        session.getTransaction().commit();

        System.out.println("Deleted: " + res);

        session.close();
        sf.close();
    }
}