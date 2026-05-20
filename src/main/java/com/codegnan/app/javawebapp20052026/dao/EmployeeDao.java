package com.codegnan.app.javawebapp20052026.dao;

public interface EmployeeDao {
	boolean save(String firstName, String lastName, String dateOfBirth, String username, String password);
	boolean findByUsernameAndPassword(String username, String password);
}