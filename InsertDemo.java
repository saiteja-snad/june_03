package org.snad.main;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.snad.entity.Employee;
import org.snad.util.HibernateUtil;

public class InsertDemo {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Employee emp4 = new Employee(4, "Sai", 50000);
        Employee emp1 = new Employee(2, "anu", 62653);
        Employee emp2 = new Employee(3, "parsad", 55218);

        session.persist(emp4);
        //session.persist(emp2);
        
        tx.commit();
        session.close();

        System.out.println("Employee inserted successfully");
    }
}