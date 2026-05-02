package com.klef.fsad.exam;

import jakarta.persistence.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.List;

@Component
public class ClientDemo implements CommandLineRunner
{
    @PersistenceContext
    private EntityManager em;

    @Override
    public void run(String... args) throws Exception
    {
        // I. Insert records
        em.getTransaction().begin();

        Invoice i1 = new Invoice("Inv1", new Date(), "PAID", 1000);
        Invoice i2 = new Invoice("Inv2", new Date(), "PENDING", 2000);

        em.persist(i1);
        em.persist(i2);

        em.getTransaction().commit();

        // II. View all records (HQL)
        List<Invoice> list = em.createQuery("from Invoice", Invoice.class).getResultList();

        System.out.println("=== ALL RECORDS ===");
        for(Invoice i : list)
        {
            System.out.println(i.getId()+" "+i.getName()+" "+i.getStatus());
        }

        // HQL with positional parameter
        List<Invoice> l2 = em.createQuery("from Invoice where status=?1", Invoice.class)
                             .setParameter(1, "PAID")
                             .getResultList();

        System.out.println("=== FILTERED ===");
        for(Invoice i : l2)
        {
            System.out.println(i.getName());
        }
    }
}