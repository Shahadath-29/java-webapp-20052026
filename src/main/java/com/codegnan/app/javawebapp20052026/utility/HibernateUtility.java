package com.codegnan.app.javawebapp20052026.utility;

import org.hibernate.SessionFactory;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;


import com.codegnan.app.javawebapp20052026.entity.Credentials;
import com.codegnan.app.javawebapp20052026.entity.Employee;

public class HibernateUtility {
	private static SessionFactory sessionFactory;
	
	static {
		sessionFactory = new MetadataSources(new StandardServiceRegistryBuilder().build())             
                .addAnnotatedClass(Employee.class)
                .addAnnotatedClass(Credentials.class)
                .buildMetadata()                  
                .buildSessionFactory();
	}
	
	public static SessionFactory getSessionFactory() {
		return sessionFactory;
	}
}