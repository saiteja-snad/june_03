package org.snad.main;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.snad.entity.Employee;
import org.snad.util.HibernateUtil;
public class UpdateDemo {
public static void main(String[] args) {
	Session s=HibernateUtil.getSessionFactory().openSession();
	Transaction tx=s.beginTransaction();
	Employee emp=s.get(Employee.class, 1);
	if(emp!=null) {
		emp.setSalary(60000);
		//s.merge(emp);
		tx.commit();
		System.out.println("Employee Updated Successfully");
	}else {
        System.out.println("Employee Not Found");
    }
	}
}
