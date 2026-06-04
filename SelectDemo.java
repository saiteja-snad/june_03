package org.snad.main;

import org.hibernate.Session;
import org.snad.entity.Employee;
import org.snad.util.HibernateUtil;

public class SelectDemo {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Employee emp = session.get(Employee.class, 1);

        if(emp != null) {
            System.out.println("Id : " + emp.getId());
            System.out.println("Name : " + emp.getName());
            System.out.println("Salary : " + emp.getSalary());
        } else {
            System.out.println("Employee Not Found");
        }

        session.close();
    }
}