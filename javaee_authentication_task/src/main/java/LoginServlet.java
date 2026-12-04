import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

public class LoginServlet extends HttpServlet {
    private Connection connection;
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        connection = (Connection) getServletContext().getAttribute("db-connection");

    }
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {

        HttpSession session = request.getSession(false);
        if(session != null){
            String sessionUserNameAttribute = session.getAttribute("user-name").toString();
            if(sessionUserNameAttribute != null)
                request.getRequestDispatcher("/welcome.html").forward(request, response);
            else
                request.getRequestDispatcher("/login.html").forward(request, response);
            return;
        }else{
            Cookie[] cookies = request.getCookies();
            if(cookies != null){
            for(Cookie cookie : cookies){
                String name = cookie.getName();
                String value = cookie.getValue();
                if(name.equalsIgnoreCase("remember-me")){
                    HttpSession session1 = request.getSession(true);
                    session1.setAttribute("user-name", value);
                    request.getRequestDispatcher("/welcome.html").forward(request, response);
                    return;
                }
            }
            request.getRequestDispatcher("/welcome.html").forward(request, response);
            }

        }
        request.getRequestDispatcher("/login.html").forward(request, response);

    }

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String userName = request.getParameter("user-name");
        String password = request.getParameter("password");
        String rememberMe = request.getParameter("remember-me");


        String querySelectByUsername = "select * from users where userName = ? limit 1";


        try(PreparedStatement selectPSByUsername = connection.prepareStatement(querySelectByUsername);) {
            selectPSByUsername.setString(1, userName);
            ResultSet resultSet1 = selectPSByUsername.executeQuery();
            if (resultSet1.next()) { // exists by user name
                    if(resultSet1.getString("password").equalsIgnoreCase(password)){ // exists by user name and password
                        HttpSession session = request.getSession(true);
                        session.setAttribute("user-name", userName);
                        session.setMaxInactiveInterval(30*60);
                        if(rememberMe != null){
                            Cookie rememberMeCookie = new Cookie("remember-me", userName);
                            rememberMeCookie.setMaxAge(24*60*60);
                            response.addCookie(rememberMeCookie);
                        }
                        response.sendRedirect(request.getContextPath()+"/welcome.html");
                        return;
                    }
            }else{ // not exists, need signup
                response.sendRedirect(request.getContextPath() + "/signup.html");
                return;
            }
            response.sendRedirect(request.getContextPath() + "/Login");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public void destroy() {

    }
}
