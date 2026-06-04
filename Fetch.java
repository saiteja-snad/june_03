package org.snad.main;

import org.hibernate.Session;
import org.snad.entity.Department;
import org.snad.entity.Employee;
import org.snad.util.utildemo;

public class Fetch {
	public static void main(String[] args) {
		
	
Session s=utildemo.GetSessionFactory().openSession();
Department dept=s.get(Department.class, 101);
System.out.println(dept.getDeptName());
for(Employee e: dept.getEmployee()) {
	System.out.println(e.getName());
}
}
}