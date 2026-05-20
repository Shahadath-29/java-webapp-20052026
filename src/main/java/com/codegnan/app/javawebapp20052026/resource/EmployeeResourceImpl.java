package com.codegnan.app.javawebapp20052026.resource;


import com.codegnan.app.javawebapp20052026.service.EmployeeService;
import com.codegnan.app.javawebapp20052026.service.EmployeeServiceImpl;

import jakarta.ws.rs.FormParam;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;

@Path("/employee")
public class EmployeeResourceImpl implements EmployeeResource {
	private EmployeeService employeeService = new EmployeeServiceImpl();
	
	
	@POST
	@Path("/signup")
	@Override  
	public String signUp(@FormParam("fname") String firstName,@FormParam("lname") String lastName,@FormParam("dob") String dateOfBirth,@FormParam("uname") String username,@FormParam("lpass") String password) {
		String responseText = "";
		
		
		
		boolean isEmployeeSaved = employeeService.signUp(firstName, lastName, dateOfBirth, username, password);
		if (isEmployeeSaved) {
			responseText = "employee-signup-success";
		} else {
			responseText = "employee-signup-failure";
		}
		return responseText;
	}

	@POST
	@Path("/signin")
	@Override
	public String signIn(@FormParam("uname") String username,@FormParam("lpass") String password) {
		String responseText = "";
		
		
			boolean isSignInSuccess = employeeService.signIn(username, password);
			if (isSignInSuccess) {
				responseText="Success";
			} else {
				responseText = "failure";
			}
		
		return responseText;
	}
}

