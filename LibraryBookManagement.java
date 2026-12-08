import java.sql.*;
import java.util.Scanner;
public class LibraryBookManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String url = "jdbc:mysql://localhost:3306/library_db";
        String username = "root";
        String password = "your_password";
        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Database connected successfully!");
            int choice;
            do {
                System.out.println("\n--- Library Book Management ---");
                System.out.println("1. Insert New Book");
                System.out.println("2. Display All Books");
                System.out.println("3. Search Book by ID");
                System.out.println("4. Update Book Price and Copies");
                System.out.println("5. Delete Book");
                System.out.println("6. Display Available Books");
                System.out.println("7. Exit");
                System.out.print("Enter your choice: ");
                choice = sc.nextInt();
                sc.nextLine();
                switch (choice) {
                    case 1:
                        System.out.print("Enter book name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter author: ");
                        String author = sc.nextLine();
                        System.out.print("Enter price: ");
                        double price = sc.nextDouble();
                        System.out.print("Enter available copies: ");
                        int copies = sc.nextInt();
                        String insert = "INSERT INTO books(book_name, author, price, available_copies) VALUES (?, ?, ?, ?)";
                        PreparedStatement ps1 = con.prepareStatement(insert);
                        ps1.setString(1, name);
                        ps1.setString(2, author);
                        ps1.setDouble(3, price);
                        ps1.setInt(4, copies);
                        if (ps1.executeUpdate() > 0) {
                            System.out.println("Book inserted successfully!");
                        }
                        ps1.close();
                        break;
                    case 2:
                        Statement st = con.createStatement();
                        ResultSet rs = st.executeQuery("SELECT * FROM books");
                        while (rs.next()) {
                            System.out.println(
                                rs.getInt("book_id") + " " +
                                rs.getString("book_name") + " " +
                                rs.getString("author") + " " +
                                rs.getDouble("price") + " " +
                                rs.getInt("available_copies")
                            );
                        }
                        rs.close();
                        st.close();
                        break;
                    case 3:
                        System.out.print("Enter book ID: ");
                        int id = sc.nextInt();
                        PreparedStatement ps2 = con.prepareStatement(
                            "SELECT * FROM books WHERE book_id = ?"
                        );
                        ps2.setInt(1, id);
                        ResultSet rs2 = ps2.executeQuery();
                        if (rs2.next()) {
                            System.out.println("Book ID: " + rs2.getInt("book_id"));
                            System.out.println("Book Name: " + rs2.getString("book_name"));
                            System.out.println("Author: " + rs2.getString("author"));
                            System.out.println("Price: " + rs2.getDouble("price"));
                            System.out.println("Available Copies: " + rs2.getInt("available_copies"));
                        } else {
                            System.out.println("Book not found!");
                        }
                        rs2.close();
                        ps2.close();
                        break;
                    case 4:
                        System.out.print("Enter book ID: ");
                        id = sc.nextInt();
                        System.out.print("Enter new price: ");
                        price = sc.nextDouble();
                        System.out.print("Enter new available copies: ");
                        copies = sc.nextInt();
                        PreparedStatement ps3 = con.prepareStatement(
                            "UPDATE books SET price = ?, available_copies = ? WHERE book_id = ?"
                        );
                        ps3.setDouble(1, price);
                        ps3.setInt(2, copies);
                        ps3.setInt(3, id);
                        if (ps3.executeUpdate() > 0) {
                            System.out.println("Book updated successfully!");
                        } else {
                            System.out.println("Book not found!");
                        }
                        ps3.close();
                        break;
                    case 5:
                        System.out.print("Enter book ID to delete: ");
                        id = sc.nextInt();
                        PreparedStatement ps4 = con.prepareStatement(
                            "DELETE FROM books WHERE book_id = ?"
                        );
                        ps4.setInt(1, id);

                        if (ps4.executeUpdate() > 0) {
                            System.out.println("Book deleted successfully!");
                        } else {
                            System.out.println("Book not found!");
                        }
                        ps4.close();
                        break;
                    case 6:
                        Statement st2 = con.createStatement();
                        ResultSet rs3 = st2.executeQuery(
                            "SELECT * FROM books WHERE available_copies > 0"
                        );
                        while (rs3.next()) {
                            System.out.println(
                                rs3.getInt("book_id") + " " +
                                rs3.getString("book_name") + " " +
                                rs3.getString("author") + " " +
                                rs3.getDouble("price") + " " +
                                rs3.getInt("available_copies")
                            );
                        }
                        rs3.close();
                        st2.close();
                        break;
                    case 7:
                        System.out.println("Exiting Library Management...");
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
