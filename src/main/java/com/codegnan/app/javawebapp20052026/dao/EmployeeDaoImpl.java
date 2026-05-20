package com.codegnan.app.javawebapp20052026.dao;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.codegnan.app.javawebapp20052026.entity.Credentials;
import com.codegnan.app.javawebapp20052026.entity.Employee;
import com.codegnan.app.javawebapp20052026.utility.HibernateUtility;


public class EmployeeDaoImpl implements EmployeeDao {
	@Override
	public boolean save(String firstName, String lastName, String dateOfBirth, String username, String password) {
		boolean isSaved = true;

		SessionFactory sessionFactory = HibernateUtility.getSessionFactory();
		Session session = sessionFactory.openSession();
		Transaction transaction = session.beginTransaction();
		
		Credentials credentials = new Credentials();
		credentials.setUsername(username);
		credentials.setPassword(password);
		
		Employee employee = new Employee();
		employee.setFirstName(firstName);
		employee.setLastName(lastName);
		employee.setDateOfBirth(dateOfBirth);
		employee.setCredentials(credentials);
		
		try {
			session.persist(employee);
		} catch(Exception ex) {
			isSaved = false;
			
			ex.printStackTrace();
		}

		transaction.commit();
		session.close();
		

		return isSaved;
	}
	
	@Override
	public boolean findByUsernameAndPassword(String username, String password) {
		boolean isFound= false;
		
		SessionFactory sessionFactory = HibernateUtility.getSessionFactory();
		Session session = sessionFactory.openSession();

		String hqlQuery = "FROM Employee e WHERE e.credentials.username='" + username + "' AND e.credentials.password='" + password + "'";
		Query query = session.createQuery(hqlQuery, Employee.class);
		
		List<Employee> list = query.getResultList();
		if (!(list.isEmpty())) {
			isFound=true;
		}
		
		session.close();
		
		return isFound;
	}
}