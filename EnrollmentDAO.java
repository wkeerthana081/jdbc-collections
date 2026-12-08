
import java.sql.*;

public class EnrollmentDAO {

    public void enrollStudent(int studentId, int courseId,
                              double amountPaid) throws SQLException {

        String sql = "INSERT INTO enrollments(student_id,course_id,amount_paid,enrollment_status) VALUES(?,?,?,'Active')";

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, studentId);
                ps.setInt(2, courseId);
                ps.setDouble(3, amountPaid);

                ps.executeUpdate();
                con.commit();

                System.out.println("Student enrolled successfully");

            } catch (SQLException e) {
                con.rollback();
                throw e;
            } finally {
                con.setAutoCommit(true);
            }
        }
    }

    public void displayEnrolledStudents() throws SQLException {

        String sql = "SELECT s.student_name,c.course_name " +
                     "FROM enrollments e " +
                     "JOIN students s ON e.student_id=s.student_id " +
                     "JOIN courses c ON e.course_id=c.course_id";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("Student Name | Course Name");

            while (rs.next()) {
                System.out.println(
                    rs.getString("student_name") + " | " +
                    rs.getString("course_name")
                );
            }
        }
    }

    public void calculatePendingFees() throws SQLException {

        String sql = "SELECT e.enrollment_id,s.student_name,c.course_name," +
                     "c.course_fee,e.amount_paid," +
                     "(c.course_fee-e.amount_paid) AS pending_fee " +
                     "FROM enrollments e " +
                     "JOIN students s ON e.student_id=s.student_id " +
                     "JOIN courses c ON e.course_id=c.course_id";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("ID | Student | Course | Paid | Pending");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("enrollment_id") + " | " +
                    rs.getString("student_name") + " | " +
                    rs.getString("course_name") + " | " +
                    rs.getDouble("amount_paid") + " | " +
                    rs.getDouble("pending_fee")
                );
            }
        }
    }

    public void totalAmountCollected() throws SQLException {

        String sql = "SELECT c.course_name," +
                     "SUM(e.amount_paid) AS total_collected " +
                     "FROM courses c " +
                     "LEFT JOIN enrollments e ON c.course_id=e.course_id " +
                     "GROUP BY c.course_id,c.course_name";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("Course Name | Total Collected");

            while (rs.next()) {
                System.out.println(
                    rs.getString("course_name") + " | " +
                    rs.getDouble("total_collected")
                );
            }
        }
    }
}
