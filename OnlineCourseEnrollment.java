import java.sql.*;
import java.util.Scanner;
public class OnlineCourseEnrollment {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String url = "jdbc:mysql://localhost:3306/course_db";
        String username = "root";
        String password = "your_password";
        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Database connected successfully!");
            int choice;
            do {
                System.out.println("\n--- Online Course Enrollment ---");
                System.out.println("1. Insert Enrollment");
                System.out.println("2. Display All Enrollments");
                System.out.println("3. Search Enrollment by Email");
                System.out.println("4. Update Amount Paid");
                System.out.println("5. Delete Enrollment");
                System.out.println("6. Display Students with Pending Fees");
                System.out.println("7. Exit");
                System.out.print("Enter your choice: ");
                choice = sc.nextInt();
                sc.nextLine();
                switch (choice) {
                    case 1:
                        System.out.print("Enter student name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter email: ");
                        String email = sc.nextLine();
                        System.out.print("Enter course name: ");
                        String course = sc.nextLine();
                        System.out.print("Enter course fee: ");
                        double fee = sc.nextDouble();
                        System.out.print("Enter amount paid: ");
                        double paid = sc.nextDouble();
                        sc.nextLine();
                        if (fee < 0 || paid < 0 || paid > fee) {
                            System.out.println("Invalid fee or amount paid!");
                            break;
                        }
                        String status = (paid == fee) ? "Paid" : "Pending";
                        String insert = "INSERT INTO enrollments(student_name, email, course_name, course_fee, amount_paid, status) VALUES (?, ?, ?, ?, ?, ?)";
                        PreparedStatement ps1 = con.prepareStatement(insert);
                        ps1.setString(1, name);
                        ps1.setString(2, email);
                        ps1.setString(3, course);
                        ps1.setDouble(4, fee);
                        ps1.setDouble(5, paid);
                        ps1.setString(6, status);
                        if (ps1.executeUpdate() > 0) {
                            System.out.println("Enrollment added successfully!");
                        }
                        ps1.close();
                        break;
                    case 2:
                        Statement st = con.createStatement();
                        ResultSet rs = st.executeQuery("SELECT * FROM enrollments");

                        while (rs.next()) {
                            System.out.println(
                                rs.getInt("enrollment_id") + " " +
                                rs.getString("student_name") + " " +
                                rs.getString("email") + " " +
                                rs.getString("course_name") + " " +
                                rs.getDouble("course_fee") + " " +
                                rs.getDouble("amount_paid") + " " +
                                rs.getString("status")
                            );
                        }
                        rs.close();
                        st.close();
                        break;

                    case 3:
                        System.out.print("Enter student email: ");
                        email = sc.nextLine();

                        PreparedStatement ps2 = con.prepareStatement(
                            "SELECT * FROM enrollments WHERE email = ?"
                        );
                        ps2.setString(1, email);

                        ResultSet rs2 = ps2.executeQuery();

                        if (rs2.next()) {
                            System.out.println("Enrollment ID: " + rs2.getInt("enrollment_id"));
                            System.out.println("Student Name: " + rs2.getString("student_name"));
                            System.out.println("Email: " + rs2.getString("email"));
                            System.out.println("Course: " + rs2.getString("course_name"));
                            System.out.println("Course Fee: " + rs2.getDouble("course_fee"));
                            System.out.println("Amount Paid: " + rs2.getDouble("amount_paid"));
                            System.out.println("Status: " + rs2.getString("status"));
                        } else {
                            System.out.println("Enrollment not found!");
                        }
                        rs2.close();
                        ps2.close();
                        break;

                    case 4:
                        System.out.print("Enter enrollment ID: ");
                        int id = sc.nextInt();

                        System.out.print("Enter new amount paid: ");
                        paid = sc.nextDouble();

                        PreparedStatement ps3 = con.prepareStatement(
                            "UPDATE enrollments SET amount_paid = ?, status = CASE WHEN ? >= course_fee THEN 'Paid' ELSE 'Pending' END WHERE enrollment_id = ? AND ? >= 0 AND ? <= course_fee"
                        );

                        ps3.setDouble(1, paid);
                        ps3.setDouble(2, paid);
                        ps3.setInt(3, id);
                        ps3.setDouble(4, paid);
                        ps3.setDouble(5, paid);

                        if (ps3.executeUpdate() > 0) {
                            System.out.println("Amount paid updated successfully!");
                        } else {
                            System.out.println("Invalid amount or enrollment not found!");
                        }
                        ps3.close();
                        break;

                    case 5:
                        System.out.print("Enter enrollment ID to delete: ");
                        id = sc.nextInt();

                        PreparedStatement ps4 = con.prepareStatement(
                            "DELETE FROM enrollments WHERE enrollment_id = ?"
                        );
                        ps4.setInt(1, id);

                        if (ps4.executeUpdate() > 0) {
                            System.out.println("Enrollment deleted successfully!");
                        } else {
                            System.out.println("Enrollment not found!");
                        }
                        ps4.close();
                        break;

                    case 6:
                        Statement st2 = con.createStatement();
                        ResultSet rs3 = st2.executeQuery(
                            "SELECT * FROM enrollments WHERE amount_paid < course_fee"
                        );

                        while (rs3.next()) {
                            System.out.println(
                                rs3.getInt("enrollment_id") + " " +
                                rs3.getString("student_name") + " " +
                                rs3.getString("email") + " " +
                                rs3.getString("course_name") + " " +
                                "Pending Amount: " +
                                (rs3.getDouble("course_fee") - rs3.getDouble("amount_paid"))
                            );
                        }
                        rs3.close();
                        st2.close();
                        break;

                    case 7:
                        System.out.println("Exiting Course Enrollment...");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } while (choice != 7);

            con.close();

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }

        sc.close();
    }
}
