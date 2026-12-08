import java.sql.Connection;
import java.sql.DriverManager;
<<<<<<< HEAD
import java.sql.SQLException;

public class DBConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/training_institute_db";
    private static final String USER = "root";
    private static final String PASSWORD = "keerthu@8889";

    public static Connection getConnection() throws SQLException {
=======
public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/employee_db";
    private static final String USER = "root";
    private static final String PASSWORD = "keerthu@8889";
    public static Connection getConnection() throws Exception {
>>>>>>> b91fd4b4d0067094a23db56ab318c88ae04f9e33
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
