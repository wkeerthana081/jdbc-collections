import java.util.ArrayList;
import java.util.Scanner;
class Student{
    int StudentId;
    String studentName;
    String department;
    double marks;
    Student(int StudentId, String studentName, String department, double marks){
        this.StudentId = StudentId;
        this.studentName = studentName;
        this.department = department;
        this.marks = marks;
    }
    void displayDetails(){
        System.out.println("Student Id:" + StudentId);
        System.out.println("Student Name:" + studentName);
        System.out.println("Department:" + department);
        System.out.println("Marks:" + marks);
    }
}
public class StudentRecord{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();
        int choice;
        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student Marks");
            System.out.println("5. Delete Student");
            System.out.println("6. Display Students Above 80 Marks");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            switch(choice){
                case 1:
                    System.out.println("Enter student id:");
                    int studentId = sc.nextInt();
                    sc.nextLine();
                    boolean exists = false;
                    for(Student s : students){
                        if(s.StudentId == studentId){
                            exists = true;
                            break;
                        }
                    }
                    if(exists){
                        System.out.println("Student already exists!");
                        break;
                    }
                    System.out.println("Enter student name:");
                    String studentName = sc.next();
                    System.out.println("Enter department:");
                    String department = sc.next();
                    System.out.println("Enter marks:");
                    double marks = sc.nextDouble();
                    students.add(new Student(studentId, studentName, department, marks));
                    System.out.println("Student added successfully.....");
                    break;
                case 2:
                    if(students.isEmpty()){
                        System.out.println("No records found!");
                    }
                    else {
                        for(Student s : students){
                            s.displayDetails();
                        }
                    }
                    break;
                case 3:
                    System.out.println("Enter student id to search:");
                    int searchId = sc.nextInt();
                    boolean found = false;
                    for(Student s : students){
                        if(s.StudentId==searchId){
                            System.out.println("Student found");
                            s.displayDetails();
                            found = true;
                            break;
                        }
                    }
                    if(!found){
                        System.out.println("Student not found");
                    }
                    break;
                case 4:
                    System.out.println("Update student marks");
                    System.out.println("Enter student id:");
                    int updateId = sc.nextInt();
                    found = false;
                    for(Student s: students){
                        if(s.StudentId == updateId){
                            System.out.println("Enter new marks:");
                            s.marks= sc.nextDouble();
                            System.out.println("Marks updated successfully!");
                            found = true;
                            break;
                        }
                    }
                    if(!found){
                        System.out.println("Student not found");
                    }
                    break;
                case 5:
                    System.out.print("Enter Student ID to delete: ");
                    int deleteId = sc.nextInt();
                    found = false;
                    for (int i = 0; i < students.size(); i++) {
                        if (students.get(i).StudentId == deleteId) {
                            students.remove(i);
                            System.out.println("Student deleted successfully!");
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Student not found!");
                    }
                    break;
                case 6:
                    found = false;
                    System.out.println("Students Scoring Above 80:");
                    for (Student s : students) {
                        if (s.marks > 80) {
                            s.displayDetails();
                            found = true;
                        }
                    }
                    if (!found) {
                        System.out.println("No students scored above 80.");
                    }
                    break;
                case 7:
                    System.out.println("Exit \n Thankuuuuuuuu");
                    break;

                default:
                    System.out.println("Invalid choice");
            }
        } while (choice != 7);
        sc.close();
    }
}