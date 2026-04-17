public class Course {
    private int courseId;
    private String courseName;
    private String courseAdmin;
    private int quiz;
    private int handson;

    public Course(int courseId, String courseName, String courseAdmin, int quiz, int handson) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.courseAdmin = courseAdmin;
        this.quiz = quiz;
        this.handson = handson;
    }

    public int getCourseId() { return courseId; }
    public String getCourseName() { return courseName; }
    public String getCourseAdmin() { return courseAdmin; }
    public int getQuiz() { return quiz; }
    public int getHandson() { return handson; }
}