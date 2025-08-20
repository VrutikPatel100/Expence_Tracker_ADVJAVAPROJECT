package com.controller;

import java.io.IOException;
import java.net.http.HttpClient;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/SignupController")
public class SignupController extends HttpServlet{
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		
		// read (firstname , email , lastname , password , city)
		
		String firstname = request.getParameter("firstName");
		String lastname = request.getParameter("lastName");
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		String city = request.getParameter("city");
		
		
		//validation
		
		boolean isError = false;
		
		if(firstname == null || firstname.isBlank())
		{
			isError = true;
			request.setAttribute("FirstNameError", "Enter Your First Name");
		}else if(!firstname.matches("[a-zA-Z]+"))
		{
			isError = true;
			request.setAttribute("FirstNameError", "only letters and spaces allowed");
		}
		
		
		if(lastname == null || lastname.isBlank())
		{
			isError = true;
			request.setAttribute("LastNameError", "Enter Your Last Name");
		}else if(!lastname.matches("[a-zA-Z]+"))
		{
			isError = true;
			request.setAttribute("LastNameError", "Only Letters And Space Allowed");
		}
		
		
		if(email == null || email.isBlank())
		{
			isError = true;
			request.setAttribute("EmailError", "Enter A Valid Email");
		}else if (!email.matches("^[\\w.-]+@[\\w.-]+\\.[A-Za-z]{2,6}$"))
		{
			isError = true;
			request.setAttribute("EmailError", "Enter A Valid Email Address");
		}
		
		if(password == null || password.isBlank())
		{
			isError = true;
			request.setAttribute("PasswordError", "Enter A Password");
		}else if(password.length() < 6)
		{
			isError = true;
			request.setAttribute("PasswordError", "Password Must Be Atlest 6 Characters");
		}
		
		
		if(city ==null || city.isBlank())
		{
			isError = true;
			request.setAttribute("CityError", "Select A City");
		}
		
		request.setAttribute("firstName", firstname);
		request.setAttribute("lastName", lastname);
        request.setAttribute("email", email);
        request.setAttribute("city", city);
		//validation success
		//db insert
		
		//open login page
		
        if (isError) {
            RequestDispatcher rd = request.getRequestDispatcher("Signup.jsp");
            rd.forward(request, response);
        } else {
            // Simulate saving to DB
            request.setAttribute("message", "Welcome " + firstname + "! Please log in.");
            RequestDispatcher rd = request.getRequestDispatcher("Login.jsp");
            rd.forward(request, response);
        }
		
	}
}
