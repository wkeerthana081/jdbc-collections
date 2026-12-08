import java.util.LinkedList;
import java.util.Scanner;
public class EmployeeManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList<Integer> employees = new LinkedList<>();
        int choice;
         do {
            System.out.println("\n===== EMPLOYEE ATTENDANCE SYSTEM =====");
            System.out.println("1. Employee Check In");
            System.out.println("2. Employee Check Out");
            System.out.println("3. Display Present Employees");
            System.out.println("4. Search Employee");
            System.out.println("5. Total Employees Present");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Enter employee id:");
                    int id = sc.nextInt();
                    if(employees.contains(id)){
                        System.out.println("Employee already check in");
                    } else {
                        employees.add(id);
                        System.out.println("Employee checked in successfully!");
                    }
                    break;

                case 2:
                    System.out.println("Enter employee id to remove:");
                    int removeId = sc.nextInt();
                    if(employees.remove(Integer.valueOf(removeId))){
                        System.out.println("Employee checkedd out");
                    } else {
                        System.out.println("Employee not found");
                    }
                case 3:
                    if (employees.isEmpty()) {
                        System.out.println("No employees are present!");
                    } else {
                        System.out.println("Currently Present Employees:");
                        for (int emp : employees) {
                            System.out.println("Employee ID: " + emp);
                        }
                    }
                    break;
                case 4:
                    System.out.println("Enter id to search:");
                    int searchId = sc.nextInt();
                    if(employees.contains(searchId)){
                        System.out.println("Employee present");
                    } else {
                        System.out.println("Employee not present");
                    }
                    break;
                case 5:
                    System.out.println("Employees present:" + employees.size());
                    break;
                case 6:
                    System.out.println("Existing.....Thankuuuuuuu");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
         } while(choice!=6);
         sc.close();
    }
}
