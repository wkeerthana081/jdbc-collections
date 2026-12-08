import java.util.HashSet;
import java.util.Scanner;
public class EmailManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashSet<String> email = new HashSet<>();
        int choice;
        do { 
            System.out.println("\n===== EMAIL MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Email");
            System.out.println("2. Search Email");
            System.out.println("3. Remove Email");
            System.out.println("4. Display All Emails");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("Adding email");
                    String newemail = sc.next();
                    if(email.add(newemail)){
                        System.out.println("Email added successfully");
                    }
                    else {
                        System.out.println("Already exists");
                    }
                    break;
                    case 2:
                        System.out.println("Enter email to search");
                        String searchemail = sc.next();
                        if(email.contains(searchemail)){
                            System.out.println("Email present");
                        }
                        else {
                            System.out.println("Not present");
                        }
                        break;
                    case 3:
                        System.out.println("Enter email to remove");
                        String remove = sc.next();
                        if(email.remove(String.valueOf(remove))){
                            System.out.println("Removed");
                        } else {
                            System.out.println("Not found");
                        }
                        break;
                    case 4:
                        if(email.isEmpty()){
                            System.out.println("No emails found");
                        } else {
                            System.out.println("Emails areg:");
                            for(String em : email){
                                System.out.println(em);
                            }
                        }
                        break;
                    case 5:
                        System.out.println("Exit..Thankuu");
                        break;
                default:
                    System.out.println("Invalid email");
            }
        } while (choice!=5);
        sc.close();
    }
}
