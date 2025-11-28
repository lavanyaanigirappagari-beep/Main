package com.gqt;
import java.io.IOException;
import java.sql.Statement;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
public class DisplayRecord<HttpSession> extends HttpServlet {
	protected <Query> void doGet(HttpServletRequest request, HttpServletResponse response)throws ServletException,IOException){
		SessionFactory sf=new Configuration().configure().buildSessionFactory();
		HttpSession session=(Object sf.openSession());
		Query q=session.createQuery("from Student");
		List<Statement> l =( (Object) q).getResultList();

		//Creating a new session
		
		HttpSession hs=request.getSession(true);
		hs.setAttribute("Student", 1);
		//loading disp.jsp
		
		response.sendRedirect("1/disp.jsp");
	}
	protected void doPost(HttpServletRequest request,HttpServletResponse response)throws ServletException,IOException{
		doGet(request,response);
	}
	

}
