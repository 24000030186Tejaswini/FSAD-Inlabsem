package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.Transaction;

import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {

        SessionFactory sf = new Configuration()
                .configure()
                .buildSessionFactory();

        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        // Insert Vehicle

        Vehicle v = new Vehicle();
        v.setName("Car");
        v.setDescription("Four wheeler");
        v.setDate(new Date());
        v.setStatus("Available");

        session.save(v);

        System.out.println("Vehicle Inserted");

        tx.commit();

        // Update Vehicle

        session.beginTransaction();

        Vehicle v1 = session.get(Vehicle.class,1);
        v1.setName("Updated Car");
        v1.setStatus("Sold");

        session.update(v1);

        session.getTransaction().commit();

        System.out.println("Vehicle Updated");

        session.close();
        sf.close();
    }
}
