package org.snad.main;

import java.util.Arrays;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.snad.entity.Department;

import org.snad.entity.Employee;
import org.snad.util.utildemo;

public class insert {
public static void main(String[] args) {
	Session s=utildemo.GetSessionFactory().openSession();
	Transaction tx=s.beginTransaction();
	Department dept =
	        new Department();

	dept.setDepId(101);
	dept.setDeptName("IT");

	Employee e1 =
	        new Employee(7,"Sai",50000,dept);

	Employee e2 =
	        new Employee(8,"Ravi",60000,dept);

	Employee e3 =
	        new Employee(3,"Teja",70000,dept);

	dept.setEmployee(
	        Arrays.asList(e1,e2,e3));

	s.persist(dept);
	System.out.println("insert successfull ");
}
}
