
public class Course {
    private int courseId;
    private String courseName;
    private double courseFee;
    private int duration;

    public Course(int courseId, String courseName,
                  double courseFee, int duration) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.courseFee = courseFee;
        this.duration = duration;
    }

    public int getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public double getCourseFee() {
        return courseFee;
    }

    public int getDuration() {
        return duration;
    }

    public String toString() {
        return courseId + " | " + courseName + " | " +
               courseFee + " | " + duration + " days";
    }
}
