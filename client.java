package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration();
        cfg.configure();

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        // INSERT RECORD USING PERSISTENT OBJECT
        Delivery d = new Delivery();
        d.setId(101);
        d.setName("Laptop Delivery");
        d.setDate(new Date());
        d.setStatus("Shipped");
        d.setAddress("Hyderabad");

        session.save(d);

        System.out.println("Delivery Record Inserted");

        tx.commit();

        // DELETE USING HQL WITH POSITIONAL PARAMETER
        session.beginTransaction();

        Query q = session.createQuery("delete from Delivery where id=?1");
        q.setParameter(1,101);

        int result = q.executeUpdate();

        System.out.println("Deleted Records: " + result);

        session.getTransaction().commit();

        session.close();
        sf.close();
    }
}