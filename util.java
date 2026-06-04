package org.snad.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class util {
//	private static final SessionFactory factory=
//			new Configuration()
//			.configure("hibernate.cfg.xml").buildSessionFactory();
//
//			public static SessionFactory getSessionFactory() {
//				return factory;
//}
	private static final SessionFactory f=new Configuration().configure("utildemo.cfg.xml").buildSessionFactory();
	public static SessionFactory getSessionFactory() {
		return f;
	}
}
