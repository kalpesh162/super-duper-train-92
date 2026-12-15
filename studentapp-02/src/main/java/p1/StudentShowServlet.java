package p1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/cool")
public class StudentShowServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public StudentShowServlet() {
	}

	protected void doGet(HttpServletRequest req, HttpServletResponse resp)
			throws ServletException, IOException {

		resp.setContentType("text/html");
		PrintWriter out = resp.getWriter();

		out.print("<body bgcolor='red'>");
		
		String id = req.getParameter("id");
		String name = req.getParameter("name");
		String marks = req.getParameter("marks");

		out.print("<h1>" + id + "</h1>");
		out.print("<br>");
		out.print("<h1>" + name.toUpperCase() + "</h1>");
		out.print("<br>");
		out.print("<h1>" + marks + "</h1>");
		out.print("</body>");
	}

}
