
package transport;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/BusPassServlet")
public class BusPassServlet extends HttpServlet {

    private String safe(String s) {
        return s == null ? "" : s.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;");
    }

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        String name = request.getParameter("name");
        String route = request.getParameter("route");
        String stop = request.getParameter("stop");
        String time = request.getParameter("time");
        String fee = request.getParameter("fee");

        String[] session = request.getParameterValues("session");

        out.println("<html><body style='background:#dbeafe;font-family:Arial;'>");

        out.println("<div style='width:400px;margin:50px auto;background:white;padding:30px;border-radius:15px;'>");

        out.println("<h2 style='color:green;text-align:center;'>Registration Successful!</h2>");

        out.println("<p><b>Passenger Name:</b> " + safe(name) + "</p>");
        out.println("<p><b>Route:</b> " + safe(route) + "</p>");
        out.println("<p><b>Bus Stop:</b> " + safe(stop) + "</p>");
        out.println("<p><b>Boarding Time:</b> " + safe(time) + "</p>");
        out.println("<p><b>Fee:</b> Rs." + safe(fee) + "</p>");

        out.println("<p><b>Travel Session:</b> "
                + (session != null
                ? safe(Arrays.toString(session))
                : "Not Selected") + "</p>");

        out.println("<hr>");
        out.println("<p>Register Number: XXXXX33</p>");
        out.println("<p>Server Time: " + new java.util.Date() + "</p>");

        out.println("</div></body></html>");

        out.close();
    }
}
