import java.sql.SQLException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        TrainingService service = new TrainingService();

        while (true) {

            System.out.println("\n===== TRAINING INSTITUTE MANAGEMENT =====");
            System.out.println("1. Add Student");
            System.out.println("2. Add Course");
            System.out.println("3. Enroll Student");
            System.out.println("4. Display All Students");
            System.out.println("5. Display All Courses");
            System.out.println("6. Search Student By ID");
            System.out.println("7. Update Student");
            System.out.println("8. Delete Student");
            System.out.println("9. Display Student Enrollments");
            System.out.println("10. Calculate Pending Fees");
            System.out.println("11. Total Amount Collected Per Course");
            System.out.println("12. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            try {

                switch (choice) {

                    case 1:
                        System.out.print("Enter student name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter email: ");
                        String email = sc.nextLine();

                        System.out.print("Enter phone: ");
                        String phone = sc.nextLine();

                        System.out.print("Enter department: ");
                        String department = sc.nextLine();

                        service.addStudent(
                            new Student(name, email, phone, department)
                        );
                        break;

                    case 2:
                        System.out.print("Enter course name: ");
                        String courseName = sc.nextLine();

                        System.out.print("Enter course fee: ");
                        double fee = sc.nextDouble();

                        System.out.print("Enter duration in days: ");
                        int duration = sc.nextInt();

                        service.addCourse(
                            new Course(0, courseName, fee, duration)
                        );
                        break;

                    case 3:
                        System.out.print("Enter student ID: ");
                        int sid = sc.nextInt();

                        System.out.print("Enter course ID: ");
                        int cid = sc.nextInt();

                        System.out.print("Enter amount paid: ");
                        double paid = sc.nextDouble();

                        service.enrollStudent(sid, cid, paid);
                        break;

                    case 4:
                        service.displayStudents();
                        break;

                    case 5:
                        service.displayCourses();
                        break;

                    case 6:
                        System.out.print("Enter student ID: ");
                        service.searchStudent(sc.nextInt());
                        break;

                    case 7:
                        System.out.print("Enter student ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter new name: ");
                        String newName = sc.nextLine();

                        System.out.print("Enter new email: ");
                        String newEmail = sc.nextLine();

                        System.out.print("Enter new phone: ");
                        String newPhone = sc.nextLine();

                        System.out.print("Enter new department: ");
                        String newDepartment = sc.nextLine();

                        service.updateStudent(
                            id, newName, newEmail,
                            newPhone, newDepartment
                        );
                        break;

                    case 8:
                        System.out.print("Enter student ID: ");
                        service.deleteStudent(sc.nextInt());
                        break;

                    case 9:
                        service.displayEnrollments();
                        break;

                    case 10:
                        service.displayPendingFees();
                        break;

                    case 11:
                        service.displayTotalCollection();
                        break;

                    case 12:
                        System.out.println("Thank you!");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice");
                }

            } catch (SQLException e) {
                System.out.println("Database Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                sc.nextLine();
            }
        }
    }
}
