package com.concesionario;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/coches")
public class CocheServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html;charset=UTF-8");
		PrintWriter out = response.getWriter();

		out.println("<!DOCTYPE html>");
		out.println("<html>");
		out.println("<head><title>Coches</title></head>");
		out.println("<body>");

		out.println("<h1>Coches disponibles</h1>");

		out.println("<ul>");
		out.println("<li>Toyota Corolla - 18.000€</li>");
		out.println("<li>Seat Ibiza - 14.500€</li>");
		out.println("<li>BMW Serie 1 - 25.000€</li>");
		out.println("<li>Audi A3 - 27.300€</li>");
		out.println("</ul>");

		out.println("<a href='index.html'>Volver</a>");

		out.println("</body>");
		out.println("</html>");
	}
}
