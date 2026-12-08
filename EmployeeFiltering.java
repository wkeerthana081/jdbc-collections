
import java.sql.*;
import java.util.Scanner;

public class EmployeeFiltering {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/employee_db";
        String user = "root";
        String password = "root";

        try {
            Connection con = DriverManager.getConnection(url, user, password);

            // 1. Display employees from a particular department
            System.out.println("Enter department:");
            String dept = sc.nextLine();

            String q1 = "SELECT * FROM employees WHERE department = ?";

            PreparedStatement ps1 = con.prepareStatement(q1);
            ps1.setString(1, dept);

            ResultSet rs1 = ps1.executeQuery();

            System.out.println("\nEmployees in " + dept + " Department:");

            while (rs1.next()) {
                System.out.println(
                    rs1.getInt("employee_id") + " " +
                    rs1.getString("employee_name") + " " +
                    rs1.getString("department") + " " +
                    rs1.getDouble("salary")
                );
            }

            // 2. Display employees earning above 40000
            String q2 = "SELECT * FROM employees WHERE salary > ?";

            PreparedStatement ps2 = con.prepareStatement(q2);
            ps2.setDouble(1, 40000);

            ResultSet rs2 = ps2.executeQuery();

            System.out.println("\nEmployees earning above 40000:");

            while (rs2.next()) {
                System.out.println(
                    rs2.getString("employee_name") + " " +
                    rs2.getDouble("salary")
                );
            }

            // 3. Display employees earning between 30000 and 60000
            String q3 = "SELECT * FROM employees WHERE salary BETWEEN ? AND ?";

            PreparedStatement ps3 = con.prepareStatement(q3);
            ps3.setDouble(1, 30000);
            ps3.setDouble(2, 60000);

            ResultSet rs3 = ps3.executeQuery();

            System.out.println("\nEmployees earning between 30000 and 60000:");

            while (rs3.next()) {
                System.out.println(
                    rs3.getString("employee_name") + " " +
                    rs3.getDouble("salary")
                );
            }

            // 4. Display employees sorted by salary
            String q4 = "SELECT * FROM employees ORDER BY salary ASC";

            PreparedStatement ps4 = con.prepareStatement(q4);

            ResultSet rs4 = ps4.executeQuery();

            System.out.println("\nEmployees sorted by salary:");

            while (rs4.next()) {
                System.out.println(
                    rs4.getString("employee_name") + " " +
                    rs4.getDouble("salary")
                );
            }

            // 5. Display top 5 highest-paid employees
            String q5 = "SELECT * FROM employees ORDER BY salary DESC LIMIT ?";

            PreparedStatement ps5 = con.prepareStatement(q5);
            ps5.setInt(1, 5);

            ResultSet rs5 = ps5.executeQuery();

            System.out.println("\nTop 5 Highest-Paid Employees:");

            while (rs5.next()) {
                System.out.println(
                    rs5.getString("employee_name") + " " +
                    rs5.getDouble("salary")
                );
            }

            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
