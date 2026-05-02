package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo {
    public static void main(String[] args) {

        SessionFactory factory = new Configuration().configure().buildSessionFactory();
        Session session = factory.openSession();

        Transaction tx = session.beginTransaction();

        // ✅ INSERT RECORD
        Shipment s1 = new Shipment("Laptop Delivery", new Date(), "Shipped");
        session.save(s1);

        tx.commit();
        System.out.println("Record Inserted!");

        // ✅ DELETE USING HQL (Named Parameter)
        session = factory.openSession();
        tx = session.beginTransaction();

        int deleteId = 1; // change id as needed

        Query query = session.createQuery("delete from Shipment where id = :sid");
        query.setParameter("sid", deleteId);

        int result = query.executeUpdate();

        tx.commit();

        System.out.println("Deleted Rows: " + result);

        session.close();
        factory.close();
    }
}