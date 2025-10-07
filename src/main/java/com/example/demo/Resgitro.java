package com.example.demo;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/registro0")
public class Resgitro extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        String nombre = req.getParameter("nombre");
        resp.setContentType("text/html");
        PrintWriter writer = resp.getWriter();
        writer.print("<h1>Hola: " + nombre + " Ya estas Registrado</h1>");
    }
}

