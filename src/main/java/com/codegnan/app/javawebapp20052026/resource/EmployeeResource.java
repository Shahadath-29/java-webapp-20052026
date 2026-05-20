package com.codegnan.app.javawebapp20052026.resource;

public interface EmployeeResource {
	public String signUp( String firstName,String lastName,String dateOfBirth, String username, String password);
	public String signIn(String username, String password);
}
