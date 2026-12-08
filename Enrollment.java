
public class Enrollment {
    private int enrollmentId;
    private int studentId;
    private int courseId;
    private double amountPaid;
    private String enrollmentStatus;

    public Enrollment(int enrollmentId, int studentId,
                      int courseId, double amountPaid,
                      String enrollmentStatus) {
        this.enrollmentId = enrollmentId;
        this.studentId = studentId;
        this.courseId = courseId;
        this.amountPaid = amountPaid;
        this.enrollmentStatus = enrollmentStatus;
    }

    public int getEnrollmentId() {
        return enrollmentId;
    }

    public int getStudentId() {
        return studentId;
    }

    public int getCourseId() {
        return courseId;
    }

    public double getAmountPaid() {
        return amountPaid;
    }

    public String getEnrollmentStatus() {
        return enrollmentStatus;
    }
}
