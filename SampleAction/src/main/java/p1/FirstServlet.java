package p1;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Enumeration;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/student")
public class FirstServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public FirstServlet() {
		super();
		// TODO Auto-generated constructor stub
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		out.print("<h1>");
		out.print(request.getParameter("id") + " <br>");
		out.print(request.getParameter("name") + " <br>");
		out.print(request.getParameter("marks") + " <br>");
		out.print(request.getMethod() + " <br>");
		out.print(request.getParameter("action") + " <br>");
		out.print("</h1>");
		out.print("<br>");

		Enumeration<String> itr = request.getHeaderNames();
		out.print("<h1>");
		while (itr.hasMoreElements()) {
			String key = itr.nextElement();
			out.print(key + "  " + request.getHeader(key) + "<br>");
		}
		out.print("<br>");
		out.print(request.getRequestURL());
		//http://localhost:8080/SampleAction/student
		out.print("<br>");
		out.print(request.getContextPath());
		out.print("<br>");
		out.print(request.getPathInfo());
		out.print("<h1>");
		
		StringBuffer sb=request.getRequestURL();
		String str="http://localhost:8080/SampleAction";
        String api=sb.substring(str.length());
        out.print("<h2>"+api+"</h2>");
	}

}
