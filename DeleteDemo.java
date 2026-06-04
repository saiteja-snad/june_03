package org.snad.main;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.snad.entity.Employee;
import org.snad.util.HibernateUtil;



public class DeleteDemo {
public static void main(String[] args) {
	Session s=HibernateUtil.getSessionFactory().openSession();
	Transaction tx=s.beginTransaction();
	Employee emp=s.get(Employee.class, 4);
	
	if(emp!=null) {
		s.remove(emp);
		tx.commit();
		System.out.println("employee deletes successfully");
	}else {
		System.out.println("employee not found");
	}
	s.close();
}
}
