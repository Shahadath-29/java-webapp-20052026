package com.codegnan.app.javawebapp20052026.service;

public interface EmployeeService {
	boolean signUp(String firstName, String lastName, String dateOfBirth, String username, String password);
	boolean signIn(String username, String password);
}