import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBInitializationListener implements ServletContextListener {
    private Connection connection;
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            ServletContext context = sce.getServletContext();
            connection = DriverManager.getConnection(
                    context.getInitParameter("db-url"),
                    context.getInitParameter("db-user-name"),
                    context.getInitParameter("db-password")
            );
           context.setAttribute("db-connection",connection);

        }catch (SQLException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
