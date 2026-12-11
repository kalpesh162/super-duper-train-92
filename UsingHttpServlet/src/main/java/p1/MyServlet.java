package p1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

// http://localhost:8080/UsingHttpServlet/open
public class MyServlet extends HttpServlet {

	@Override   // servive=doGet
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		System.out.println("Hello World");  // CONSOLEs
		
		resp.setContentType("text/html");
		
		PrintWriter out=resp.getWriter();
	
		out.print("<html>");
		out.print("<head>");
		out.print("</head>");
		
		out.print("<body>");
		  
		out.print("<h1>" +"Hello ALL" +"</h1>");
		 
		out.print("</body>");
		
		out.print("</html>");
			
		
		
		
	}

}
