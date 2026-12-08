
import java.sql.*;
import java.util.HashMap;

public class CourseDAO {

    public void addCourse(Course c) throws SQLException {
        String sql = "INSERT INTO courses(course_name,course_fee,duration) VALUES(?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, c.getCourseName());
            ps.setDouble(2, c.getCourseFee());
            ps.setInt(3, c.getDuration());

            ps.executeUpdate();
            System.out.println("Course added successfully");
        }
    }

    public HashMap<Integer, Course> getAllCourses() throws SQLException {
        HashMap<Integer, Course> courses = new HashMap<>();

        String sql = "SELECT * FROM courses";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Course c = new Course(
                    rs.getInt("course_id"),
                    rs.getString("course_name"),
                    rs.getDouble("course_fee"),
                    rs.getInt("duration")
                );

                courses.put(c.getCourseId(), c);
            }
        }

        return courses;
    }
}
