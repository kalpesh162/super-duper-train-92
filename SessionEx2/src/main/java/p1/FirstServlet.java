package p1;

import java.io.IOException;
import java.io.PrintWriter;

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

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		// GetParam
		String name = request.getParameter("uname");

		// create Session if session not created

		HttpSession session = request.getSession();
		session.setAttribute("user", name);

		out.print("<h1>  WELCOME  " + name + "</h1> <br>");
		out.print("<h1>");
		out.print("<a href='second'>" + "LINK" + "</a>");
		out.print("</h1>");

	}

}
