package org.snad.main;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.snad.entity.Laptop;
import org.snad.entity.Student;
import org.snad.util.util;

public class Onetooneinsert {
public static void main(String[] args) {
	Session s=util.getSessionFactory().openSession();
	Transaction tx=s.beginTransaction();
//	Laptop l=new Laptop(101,"dell");
//	Student st=new Student(1,"sql",l);
//	s.persist(l);
//	s.persist(st);
//	tx.commit();
	//s.close();
	System.out.println("insterted successfully");
	System.out.println("=========================");
	Student s1=s.get(Student.class,1);
	System.out.println(s1.getName()+"  "+s1.getLaptop().getBrand());
	
}
}
