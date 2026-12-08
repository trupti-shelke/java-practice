package com.trupti;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet implementation class HelloServlet
 */
@WebServlet("/HelloServlet")
public class HelloServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public HelloServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        response.getWriter().println("<h1>Hello Trupti! My First Servlet Program</h1>");
        response.getWriter().println("<h2>Welcome to Servlet</h2>");
        response.getWriter().println("<h3>Learning Advanced Java</h3>");
        

        response.getWriter().println("<h1>Student Information</h1>");
        response.getWriter().println("<h2>Name : Trupti Shelke</h2>");
        response.getWriter().println("<h2>Course : MCA</h2>");
        response.getWriter().println("<h2>City : Latur</h2>");
    }

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		response.setContentType("text/html");

		

		    response.getWriter().println("<h1>Student Management System</h1>");

		    response.getWriter().println("<h2>Create : Student Added</h2>");
		    response.getWriter().println("<h2>Read : Student Record Displayed</h2>");
		    response.getWriter().println("<h2>Update : Student Updated</h2>");
		    response.getWriter().println("<h2>Delete : Student Deleted</h2>");
		}

	}


