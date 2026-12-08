
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;

public class TrainingService {

    private StudentDAO studentDAO = new StudentDAO();
    private CourseDAO courseDAO = new CourseDAO();
    private EnrollmentDAO enrollmentDAO = new EnrollmentDAO();

    public void addStudent(Student s) throws SQLException {
        studentDAO.addStudent(s);
    }

    public void displayStudents() throws SQLException {
        ArrayList<Student> students = studentDAO.getAllStudents();

        for (Student s : students) {
            System.out.println(s);
        }
    }

    public void searchStudent(int id) throws SQLException {
        Student s = studentDAO.searchStudent(id);

        if (s != null) {
            System.out.println(s);
        } else {
            System.out.println("Student not found");
        }
    }

    public void updateStudent(int id, String name, String email,
                              String phone, String department)
                              throws SQLException {
        studentDAO.updateStudent(id, name, email, phone, department);
    }

    public void deleteStudent(int id) throws SQLException {
        studentDAO.deleteStudent(id);
    }

    public void addCourse(Course c) throws SQLException {
        courseDAO.addCourse(c);
    }

    public void displayCourses() throws SQLException {
        HashMap<Integer, Course> courses = courseDAO.getAllCourses();

        for (Course c : courses.values()) {
            System.out.println(c);
        }
    }

    public void enrollStudent(int studentId, int courseId,
                              double amountPaid) throws SQLException {
        enrollmentDAO.enrollStudent(studentId, courseId, amountPaid);
    }

    public void displayEnrollments() throws SQLException {
        enrollmentDAO.displayEnrolledStudents();
    }

    public void displayPendingFees() throws SQLException {
        enrollmentDAO.calculatePendingFees();
    }

    public void displayTotalCollection() throws SQLException {
        enrollmentDAO.totalAmountCollected();
    }
}
