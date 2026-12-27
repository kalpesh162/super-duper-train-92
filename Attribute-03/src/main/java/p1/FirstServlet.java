package p1;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebServlet("/first")
public class FirstServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public FirstServlet() {
    }
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		
		ServletContext context=getServletContext();
		
		ArrayList<String>friends=new ArrayList<String>();
		friends.add("Kareena");
		friends.add("Raveena");
		friends.add("Janvi");
		friends.add("Rahul");
		
		out.print("<h1>"+"THANK YOU "+"</h1>");
		
		context.setAttribute("buddies", friends);
		
		// Button GO TO /second  CLICK NEW REQUEST
		// Link  /second
		out.print("<h1>");
		out.print("<a href='second'>"+"NEXT"+"</a>");
		out.print("</h1>");
		
	
	}

}
