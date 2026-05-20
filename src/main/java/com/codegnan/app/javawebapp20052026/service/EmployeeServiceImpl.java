package com.codegnan.app.javawebapp20052026.service;

import java.util.List;



import com.codegnan.app.javawebapp20052026.dao.EmployeeDao;
import com.codegnan.app.javawebapp20052026.dao.EmployeeDaoImpl;
import com.codegnan.app.javawebapp20052026.entity.Employee;


public class EmployeeServiceImpl implements EmployeeService {
	private EmployeeDao employeeDao = new EmployeeDaoImpl();

	@Override
	public boolean signUp(String firstName, String lastName, String dateOfBirth, String username, String password) {
		return employeeDao.save(firstName, lastName, dateOfBirth, username, password);
	}

	@Override
	public boolean signIn(String username, String password) {
		return employeeDao.findByUsernameAndPassword(username, password);
	}

	
}