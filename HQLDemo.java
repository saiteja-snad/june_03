package org.snad.main;

import java.util.List;
import org.hibernate.Session;
import org.snad.entity.Employee;
import org.snad.util.HibernateUtil;

public class HQLDemo {

    public static void main(String[] args) {

        Session s = HibernateUtil.getSessionFactory().openSession();
/*
        String hql = "from Employee where salary>:sal";

        List<Employee> list =
                s.createQuery(hql, Employee.class).setParameter("sal",60000).list();

        for(Employee e : list) {
            System.out.println(
                e.getId()+" "+
                e.getName()+" "+
                e.getSalary()
            );
        }
        */
        String hql="select max(salary) from Employee";
        double Max=s.createQuery(hql,Double.class).uniqueResult();
        System.out.println(Max);
        s.close();
    }
}