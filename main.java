import java.util.List;
import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EmployeeService service = new EmployeeService();

        while (true) {

            System.out.println("\n===== EMPLOYEE MANAGEMENT SYSTEM =====");
            System.out.println("1. Insert Employee");
            System.out.println("2. Display All Employees");
            System.out.println("3. Search Employee by ID");
            System.out.println("4. Update Employee Salary");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");

            System.out.println("Enter your choice:");
            int choice = sc.nextInt();
            sc.nextLine();

            try {

                switch (choice) {

                    case 1:
                        System.out.println("Enter Employee Name:");
                        String name = sc.nextLine();

                        System.out.println("Enter Department:");
                        String department = sc.nextLine();

                        System.out.println("Enter Salary:");
                        double salary = sc.nextDouble();

                        Employee e = new Employee(name, department, salary);

                        if (service.addEmployee(e)) {
                            System.out.println("Employee inserted successfully!");
                        } else {
                            System.out.println("Employee insertion failed!");
                        }
                        break;

                    case 2:
                        List<Employee> list = service.getAllEmployees();

                        if (list.isEmpty()) {
                            System.out.println("No employees found!");
                        } else {
                            for (Employee emp : list) {
                                emp.display();
                                System.out.println("-------------------");
                            }
                        }
                        break;

                    case 3:
                        System.out.println("Enter Employee ID:");
                        int searchId = sc.nextInt();

                        Employee emp = service.searchEmployee(searchId);

                        if (emp != null) {
                            emp.display();
                        } else {
                            System.out.println("Employee not found!");
                        }
                        break;

                    case 4:
                        System.out.println("Enter Employee ID:");
                        int updateId = sc.nextInt();

                        System.out.println("Enter New Salary:");
                        double newSalary = sc.nextDouble();

                        if (service.updateSalary(updateId, newSalary)) {
                            System.out.println("Salary updated successfully!");
                        } else {
                            System.out.println("Employee not found!");
                        }
                        break;

                    case 5:
                        System.out.println("Enter Employee ID:");
                        int deleteId = sc.nextInt();

                        if (service.deleteEmployee(deleteId)) {
                            System.out.println("Employee deleted successfully!");
                        } else {
                            System.out.println("Employee not found!");
                        }
                        break;

                    case 6:
                        System.out.println("Thank you!");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (Exception ex) {
                System.out.println("Error: " + ex.getMessage());
            }
        }
    }
}
