import java.util.LinkedList;
import java.util.Scanner;

public class BrowserHistory {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList<String> browser = new LinkedList<>();
        int choice;
        do { 
            System.out.println("====Browser History Management====");
            System.out.println("1. Add website urls");
            System.out.println("2.Display browsing history");
            System.out.println("3.Remove a particular url");
            System.out.println("4.Display recently viwed website");
            System.out.println("5.Clear browsing history");
            System.out.println("6.Exit...");
            choice = sc.nextInt();
            switch(choice){
                case 1:
                    System.err.println("Add website urls.");
                    String url = sc.next();
                    if(browser.add(url)){
                        System.out.println("Website url added successfully!");
                    }
                    else {
                        System.out.println("Already exists");
                    }
                    break;
                case 2:
                    if(browser.isEmpty()){
                        System.out.println("No data found");
                    } else {
                        System.out.println("Browsing history");
                        for(String brw : browser){
                            System.out.println(brw);
                        }
                    }
                    break;
                case 3:
                    System.out.println("Enter url to remove:");
                    int remove = sc.nextInt();
                    if(browser.remove(String.valueOf(remove))){
                        System.out.println("Removed successfully");
                    } else {
                        System.out.println("Url not found");
                    }
                    break;
                case 4:
                    if(browser.isEmpty()){
                        System.out.println("Not found");
                    } else {
                        System.out.println("Recently visited websites:");
                        for(String brw : browser){
                            System.out.println(brw);
                        }
                    }
                case 5:
                    browser.clear();
                    System.out.println("Browser history cleared");
                    break;
                case 6:
                    System.out.println("Exit.. Thankuuuu");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        } while (choice!=6);
        sc.close();
    }
}
