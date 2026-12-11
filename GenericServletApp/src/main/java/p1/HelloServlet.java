package p1;

import java.io.IOException;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;

public class HelloServlet extends GenericServlet {

	@Override
	public void init() throws ServletException {
		System.out.println("Hello initi Called");
		// super.init();
	}

	@Override
	public void service(ServletRequest arg0, ServletResponse arg1) throws ServletException, IOException {

		System.out.println("Service Called");
	}

	@Override
	public void destroy() {
		System.out.println("DestroyCalled");
	}

}
