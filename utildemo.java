package org.snad.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class utildemo {
	private static final SessionFactory f=new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
	public static SessionFactory GetSessionFactory() {
		return f;
	}
}
