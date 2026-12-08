import java.sql.*;
import java.util.Scanner;

public class HospitalPatientManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/hospital_db";
        String username = "root";
        String password = "your_password";

        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Database connected successfully!");

            int choice;

            do {
                System.out.println("\n--- Hospital Patient Management ---");
                System.out.println("1. Register New Patient");
                System.out.println("2. Display All Patients");
                System.out.println("3. Search Patient by ID");
                System.out.println("4. Update Doctor and Consultation Fee");
                System.out.println("5. Delete Patient");
                System.out.println("6. Display Patients by Doctor");
                System.out.println("7. Exit");
                System.out.print("Enter your choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Enter patient name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter age: ");
                        int age = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter disease: ");
                        String disease = sc.nextLine();

                        System.out.print("Enter doctor name: ");
                        String doctor = sc.nextLine();

                        System.out.print("Enter consultation fee: ");
                        double fee = sc.nextDouble();

                        String insert = "INSERT INTO patients(patient_name, age, disease, doctor_name, consultation_fee) VALUES (?, ?, ?, ?, ?)";

                        PreparedStatement ps1 = con.prepareStatement(insert);
                        ps1.setString(1, name);
                        ps1.setInt(2, age);
                        ps1.setString(3, disease);
                        ps1.setString(4, doctor);
                        ps1.setDouble(5, fee);

                        if (ps1.executeUpdate() > 0) {
                            System.out.println("Patient registered successfully!");
                        } else {
                            System.out.println("Registration failed!");
                        }
                        ps1.close();
                        break;

                    case 2:
                        Statement st = con.createStatement();
                        ResultSet rs = st.executeQuery("SELECT * FROM patients");

                        while (rs.next()) {
                            System.out.println(
                                rs.getInt("patient_id") + " " +
                                rs.getString("patient_name") + " " +
                                rs.getInt("age") + " " +
                                rs.getString("disease") + " " +
                                rs.getString("doctor_name") + " " +
                                rs.getDouble("consultation_fee")
                            );
                        }
                        rs.close();
                        st.close();
                        break;

                    case 3:
                        System.out.print("Enter patient ID: ");
                        int id = sc.nextInt();

                        PreparedStatement ps2 = con.prepareStatement(
                            "SELECT * FROM patients WHERE patient_id = ?"
                        );
                        ps2.setInt(1, id);

                        ResultSet rs2 = ps2.executeQuery();

                        if (rs2.next()) {
                            System.out.println("Patient ID: " + rs2.getInt("patient_id"));
                            System.out.println("Patient Name: " + rs2.getString("patient_name"));
                            System.out.println("Age: " + rs2.getInt("age"));
                            System.out.println("Disease: " + rs2.getString("disease"));
                            System.out.println("Doctor Name: " + rs2.getString("doctor_name"));
                            System.out.println("Consultation Fee: " + rs2.getDouble("consultation_fee"));
                        } else {
                            System.out.println("Patient not found!");
                        }
                        rs2.close();
                        ps2.close();
                        break;

                    case 4:
                        System.out.print("Enter patient ID: ");
                        id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter new doctor name: ");
                        doctor = sc.nextLine();

                        System.out.print("Enter new consultation fee: ");
                        fee = sc.nextDouble();

                        PreparedStatement ps3 = con.prepareStatement(
                            "UPDATE patients SET doctor_name = ?, consultation_fee = ? WHERE patient_id = ?"
                        );
                        ps3.setString(1, doctor);
                        ps3.setDouble(2, fee);
                        ps3.setInt(3, id);

                        if (ps3.executeUpdate() > 0) {
                            System.out.println("Patient record updated successfully!");
                        } else {
                            System.out.println("Patient not found!");
                        }
                        ps3.close();
                        break;

                    case 5:
                        System.out.print("Enter patient ID to delete: ");
                        id = sc.nextInt();

                        PreparedStatement ps4 = con.prepareStatement(
                            "DELETE FROM patients WHERE patient_id = ?"
                        );
                        ps4.setInt(1, id);

                        if (ps4.executeUpdate() > 0) {
                            System.out.println("Patient record deleted successfully!");
                        } else {
                            System.out.println("Patient not found!");
                        }
                        ps4.close();
                        break;

                    case 6:
                        System.out.print("Enter doctor name: ");
                        doctor = sc.nextLine();

                        PreparedStatement ps5 = con.prepareStatement(
                            "SELECT * FROM patients WHERE doctor_name = ?"
                        );
                        ps5.setString(1, doctor);

                        ResultSet rs3 = ps5.executeQuery();

                        while (rs3.next()) {
                            System.out.println(
                                rs3.getInt("patient_id") + " " +
                                rs3.getString("patient_name") + " " +
                                rs3.getInt("age") + " " +
                                rs3.getString("disease") + " " +
                                rs3.getString("doctor_name") + " " +
                                rs3.getDouble("consultation_fee")
                            );
                        }
                        rs3.close();
                        ps5.close();
                        break;

                    case 7:
                        System.out.println("Exiting Hospital Patient Management...");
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
