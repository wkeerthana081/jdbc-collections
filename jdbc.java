import java.sql.*;
import java.util.Scanner;
public class jdbc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String url = "jdbc:mysql://localhost:3306/studentDB";
        String username = "root";
        String password = "keerthu@8889";
        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Database connected successfully!");
            String query = "INSERT INTO students(student_name, email, department, marks) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);
            for (int i = 0; i < 5; i++) {
                System.out.println("Enter" + i + "details");
                System.out.println("Enter name:");
                String studentName = sc.next();
                System.out.println("Enter email:");
                String email = sc.next();
                System.out.println("Enter department:");
                String department = sc.next();
                System.out.println("Enter marks:");
                double marks = sc.nextDouble();
                sc.nextLine();
                ps.setString(1, studentName);
                ps.setString(2, email);
                ps.setString(3, department);
                ps.setDouble(4, marks);
                int result = ps.executeUpdate();
                if(result > 0){
                    System.out.println("Student inserted suuccessfully");
                } else {
                    System.out.println("Failed insertion");
                }
            }
            ps.close();
            con.close();
            System.out.println("\nAll student records processed successfully!");

        } catch(Exception e){
            System.out.println("Database Error: " + e.getMessage());
        }
        sc.close();
    }
}
