
import java.sql.*;
import java.util.Scanner;

public class BankAccountManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/bank_db";
        String username = "root";
        String password = "your_password";

        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Database connected successfully!");

            int choice;

            do {
                System.out.println("\n--- Bank Account Management ---");
                System.out.println("1. Create New Account");
                System.out.println("2. Display All Accounts");
                System.out.println("3. Search Account by Number");
                System.out.println("4. Deposit Money");
                System.out.println("5. Withdraw Money");
                System.out.println("6. Exit");
                System.out.print("Enter your choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Enter account holder name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter account number: ");
                        String number = sc.nextLine();

                        System.out.print("Enter opening balance: ");
                        double balance = sc.nextDouble();

                        if (balance < 0) {
                            System.out.println("Balance cannot be negative!");
                            break;
                        }

                        String insert = "INSERT INTO accounts(account_holder, account_number, balance) VALUES (?, ?, ?)";

                        PreparedStatement ps1 = con.prepareStatement(insert);
                        ps1.setString(1, name);
                        ps1.setString(2, number);
                        ps1.setBigDecimal(3, new java.math.BigDecimal(String.valueOf(balance)));

                        if (ps1.executeUpdate() > 0) {
                            System.out.println("Account created successfully!");
                        }
                        ps1.close();
                        break;

                    case 2:
                        Statement st = con.createStatement();
                        ResultSet rs = st.executeQuery("SELECT * FROM accounts");

                        while (rs.next()) {
                            System.out.println(
                                "ID: " + rs.getInt("account_id") +
                                ", Holder: " + rs.getString("account_holder") +
                                ", Account Number: " + rs.getString("account_number") +
                                ", Balance: " + rs.getBigDecimal("balance")
                            );
                        }
                        rs.close();
                        st.close();
                        break;

                    case 3:
                        System.out.print("Enter account number: ");
                        number = sc.nextLine();

                        PreparedStatement ps2 = con.prepareStatement(
                            "SELECT * FROM accounts WHERE account_number = ?"
                        );
                        ps2.setString(1, number);

                        ResultSet rs2 = ps2.executeQuery();

                        if (rs2.next()) {
                            System.out.println("Account ID: " + rs2.getInt("account_id"));
                            System.out.println("Account Holder: " + rs2.getString("account_holder"));
                            System.out.println("Account Number: " + rs2.getString("account_number"));
                            System.out.println("Balance: " + rs2.getBigDecimal("balance"));
                        } else {
                            System.out.println("Account not found!");
                        }
                        rs2.close();
                        ps2.close();
                        break;

                    case 4:
                        System.out.print("Enter account number: ");
                        number = sc.nextLine();

                        System.out.print("Enter deposit amount: ");
                        double deposit = sc.nextDouble();

                        if (deposit <= 0) {
                            System.out.println("Deposit amount must be greater than zero!");
                            break;
                        }

                        PreparedStatement ps3 = con.prepareStatement(
                            "UPDATE accounts SET balance = balance + ? WHERE account_number = ?"
                        );
                        ps3.setBigDecimal(1, new java.math.BigDecimal(String.valueOf(deposit)));
                        ps3.setString(2, number);

                        if (ps3.executeUpdate() > 0) {
                            System.out.println("Money deposited successfully!");
                        } else {
                            System.out.println("Account not found!");
                        }
                        ps3.close();
                        break;

                    case 5:
                        System.out.print("Enter account number: ");
                        number = sc.nextLine();

                        System.out.print("Enter withdrawal amount: ");
                        double withdraw = sc.nextDouble();

                        if (withdraw <= 0) {
                            System.out.println("Withdrawal amount must be greater than zero!");
                            break;
                        }

                        PreparedStatement ps4 = con.prepareStatement(
                            "UPDATE accounts SET balance = balance - ? WHERE account_number = ? AND balance >= ?"
                        );
                        java.math.BigDecimal amount =
                            new java.math.BigDecimal(String.valueOf(withdraw));

                        ps4.setBigDecimal(1, amount);
                        ps4.setString(2, number);
                        ps4.setBigDecimal(3, amount);

                        if (ps4.executeUpdate() > 0) {
                            System.out.println("Money withdrawn successfully!");
                        } else {
                            PreparedStatement check = con.prepareStatement(
                                "SELECT balance FROM accounts WHERE account_number = ?"
                            );
                            check.setString(1, number);
                            ResultSet checkRs = check.executeQuery();

                            if (checkRs.next()) {
                                System.out.println("Insufficient balance!");
                            } else {
                                System.out.println("Account not found!");
                            }

                            checkRs.close();
                            check.close();
                        }
                        ps4.close();
                        break;

                    case 6:
                        System.out.println("Exiting Bank Account Management...");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } while (choice != 6);

            con.close();

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }

        sc.close();
    }
}
