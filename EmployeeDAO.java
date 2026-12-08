import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {

    public boolean insertEmployee(Employee e) throws Exception {

        String query = "INSERT INTO employees (employee_name, department, salary) VALUES (?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, e.getEmployeeName());
            ps.setString(2, e.getDepartment());
            ps.setDouble(3, e.getSalary());

            return ps.executeUpdate() > 0;
        }
    }

    public List<Employee> getAllEmployees() throws Exception {

        List<Employee> list = new ArrayList<>();

        String query = "SELECT * FROM employees";

        try (Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Employee e = new Employee(
                    rs.getInt("employee_id"),
                    rs.getString("employee_name"),
                    rs.getString("department"),
                    rs.getDouble("salary")
                );

                list.add(e);
            }
        }

        return list;
    }

    public Employee searchEmployee(int id) throws Exception {

        String query = "SELECT * FROM employees WHERE employee_id = ?";

        try (Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new Employee(
                        rs.getInt("employee_id"),
                        rs.getString("employee_name"),
                        rs.getString("department"),
                        rs.getDouble("salary")
                    );
                }
            }
        }

        return null;
    }

    public boolean updateSalary(int id, double salary) throws Exception {

        String query = "UPDATE employees SET salary = ? WHERE employee_id = ?";

        try (Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query)) {

            ps.setDouble(1, salary);
            ps.setInt(2, id);

            return ps.executeUpdate() > 0;
        }
    }

    public boolean deleteEmployee(int id) throws Exception {

        String query = "DELETE FROM employees WHERE employee_id = ?";

        try (Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        }
    }
}
