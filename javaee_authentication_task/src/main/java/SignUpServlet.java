import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.*;

public class SignUpServlet extends HttpServlet {

    private Connection connection ;

    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        connection = (Connection) getServletContext().getAttribute("db-connection");

    }

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        request.getRequestDispatcher("/signup.html").forward(request, response);
    }

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String userName = request.getParameter("user-name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String phone = request.getParameter("phone");
        if(userName == null || email == null || password == null || phone == null){
            response.sendRedirect(request.getContextPath()+"/fail-registration.html");
            return;
        }

        String querySelect = "select * from users where userName = ? or email = ? or phone = ? limit 1";
        String querySave = "insert into users (userName, email,password, phone) values(?,?,?,?);";

        try (PreparedStatement selectPS = connection.prepareStatement(querySelect)){
            selectPS.setString(1, userName);
            selectPS.setString(2, email);
            selectPS.setString(3, phone);
            ResultSet resultSet = selectPS.executeQuery();
            if(resultSet.next()){
                response.sendRedirect(request.getContextPath()+"/fail-registration.html");
            }else{ // - If all fields are valid and unique → Hash the password and save the user in the database.
                PreparedStatement insertPS = connection.prepareStatement(querySave);
                insertPS.setString(1, userName);
                insertPS.setString(2, email);
                insertPS.setString(3, password);
                insertPS.setString(4, phone);
                insertPS.executeUpdate();
                response.sendRedirect(request.getContextPath()+"/success-registration.html");
                insertPS.close();
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void destroy() {
    }
}
