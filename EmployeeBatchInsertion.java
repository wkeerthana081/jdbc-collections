import java.sql.*;
import java.util.Scanner;

public class EmployeeBatchInsertion {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/employee_db";
        String user = "root";
        String password = "root";

        String query = "INSERT INTO employees (employee_name, department, salary) VALUES (?, ?, ?)";

        try {
            Connection con = DriverManager.getConnection(url, user, password);

            PreparedStatement ps = con.prepareStatement(query);

            int count = 0;

            for (int i = 1; i <= 10; i++) {

                System.out.println("\nEnter Employee " + i + " Details:");

                System.out.println("Enter Employee Name:");
                String name = sc.nextLine();

                System.out.println("Enter Department:");
                String department = sc.nextLine();

                System.out.println("Enter Salary:");
                double salary = sc.nextDouble();
                sc.nextLine();

                ps.setString(1, name);
                ps.setString(2, department);
                ps.setDouble(3, salary);

                ps.addBatch();
            }

            try {
                int[] results = ps.executeBatch();

                for (int result : results) {
                    if (result == Statement.SUCCESS_NO_INFO ||
                        result > 0) {
                        count++;
                    }
                }

                System.out.println("\nBatch Insertion Completed!");
                System.out.println("Successfully Processed Records: " + count);

            } catch (BatchUpdateException e) {

                int[] results = e.getUpdateCounts();

                for (int result : results) {
                    if (result == Statement.SUCCESS_NO_INFO ||
                        result > 0) {
                        count++;
                    }
                }

                System.out.println("Batch Execution Failed!");
                System.out.println("Successfully Processed Records: " + count);
                System.out.println("Error: " + e.getMessage());
            }

            ps.close();
            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
