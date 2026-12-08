import java.sql.*;
import java.util.Scanner;

public class BankTransfer {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/bank_db";
        String user = "root";
        String password = "root";

        try {
            Connection con = DriverManager.getConnection(url, user, password);

            System.out.println("Enter Sender Account Number:");
            int sender = sc.nextInt();

            System.out.println("Enter Receiver Account Number:");
            int receiver = sc.nextInt();

            System.out.println("Enter Transfer Amount:");
            double amount = sc.nextDouble();

            if (sender == receiver || amount <= 0) {
                System.out.println("Invalid transfer details!");
                con.close();
                sc.close();
                return;
            }

            con.setAutoCommit(false);

            try {
                String check = "SELECT balance FROM accounts WHERE account_number = ?";

                PreparedStatement ps1 = con.prepareStatement(check);
                ps1.setInt(1, sender);

                ResultSet rs1 = ps1.executeQuery();

                if (!rs1.next()) {
                    throw new Exception("Sender account not found!");
                }

                double senderBalance = rs1.getDouble("balance");

                PreparedStatement ps2 = con.prepareStatement(check);
                ps2.setInt(1, receiver);

                ResultSet rs2 = ps2.executeQuery();

                if (!rs2.next()) {
                    throw new Exception("Receiver account not found!");
                }

                if (senderBalance < amount) {
                    throw new Exception("Insufficient balance!");
                }

                String deduct = "UPDATE accounts SET balance = balance - ? WHERE account_number = ?";

                PreparedStatement ps3 = con.prepareStatement(deduct);
                ps3.setDouble(1, amount);
                ps3.setInt(2, sender);

                int r1 = ps3.executeUpdate();

                if (r1 != 1) {
                    throw new Exception("Sender amount deduction failed!");
                }

                String add = "UPDATE accounts SET balance = balance + ? WHERE account_number = ?";

                PreparedStatement ps4 = con.prepareStatement(add);
                ps4.setDouble(1, amount);
                ps4.setInt(2, receiver);

                int r2 = ps4.executeUpdate();

                if (r2 != 1) {
                    throw new Exception("Receiver amount addition failed!");
                }

                con.commit();

                System.out.println("Money Transferred Successfully!");
                System.out.println("Transferred Amount: " + amount);

            } catch (Exception e) {

                con.rollback();

                System.out.println("Transaction Failed!");
                System.out.println("Reason: " + e.getMessage());
                System.out.println("Transaction Rolled Back!");
            }

            con.setAutoCommit(true);
            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
