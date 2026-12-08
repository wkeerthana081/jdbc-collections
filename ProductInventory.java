
import java.sql.*;
import java.util.Scanner;

public class ProductInventory {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/inventory_db";
        String user = "root";
        String password = "root";

        try {
            Connection con = DriverManager.getConnection(url, user, password);

            String q1 = "SELECT * FROM products WHERE quantity < ?";

            PreparedStatement ps1 = con.prepareStatement(q1);
            ps1.setInt(1, 10);

            ResultSet rs1 = ps1.executeQuery();

            System.out.println("Products with Quantity Below 10:");

            while (rs1.next()) {
                System.out.println(
                    rs1.getInt("product_id") + " " +
                    rs1.getString("product_name") + " " +
                    rs1.getInt("quantity")
                );
            }

            String q2 = "SELECT SUM(price * quantity) AS total_value FROM products";

            PreparedStatement ps2 = con.prepareStatement(q2);
            ResultSet rs2 = ps2.executeQuery();

            if (rs2.next()) {
                System.out.println("\nTotal Inventory Value: " +
                    rs2.getDouble("total_value"));
            }

            System.out.println("\nEnter category:");
            String category = sc.nextLine();

            String q3 = "SELECT * FROM products WHERE category = ?";

            PreparedStatement ps3 = con.prepareStatement(q3);
            ps3.setString(1, category);

            ResultSet rs3 = ps3.executeQuery();

            System.out.println("\nProducts in " + category + ":");

            while (rs3.next()) {
                System.out.println(
                    rs3.getString("product_name") + " " +
                    rs3.getDouble("price") + " " +
                    rs3.getInt("quantity")
                );
            }

            String q4 = "SELECT * FROM products ORDER BY price DESC LIMIT 1";

            PreparedStatement ps4 = con.prepareStatement(q4);
            ResultSet rs4 = ps4.executeQuery();

            System.out.println("\nMost Expensive Product:");

            if (rs4.next()) {
                System.out.println(
                    rs4.getString("product_name") + " " +
                    rs4.getDouble("price")
                );
            }

            String q5 = "SELECT * FROM products ORDER BY price ASC";

            PreparedStatement ps5 = con.prepareStatement(q5);
            ResultSet rs5 = ps5.executeQuery();

            System.out.println("\nProducts Sorted by Price:");

            while (rs5.next()) {
                System.out.println(
                    rs5.getString("product_name") + " " +
                    rs5.getDouble("price")
                );
            }

            System.out.println("\nEnter product ID:");
            int id = sc.nextInt();

            System.out.println("Enter new stock quantity:");
            int stock = sc.nextInt();

            String q6 = "UPDATE products SET quantity = quantity + ? WHERE product_id = ?";

            PreparedStatement ps6 = con.prepareStatement(q6);
            ps6.setInt(1, stock);
            ps6.setInt(2, id);

            int rows = ps6.executeUpdate();

            if (rows > 0) {
                System.out.println("Stock updated successfully!");
            } else {
                System.out.println("Product not found!");
            }

            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
