import java.util.Arrays;
import java.util.Scanner;

public class Student extends Person {
    private String major;
    private Course[] courses = new Course[0];
    private double[] grades = new double[0];

    public Student(String name, int age, String Id, String major) {
        super(name, age, Id);
        this.major = major;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public Course[] getCourses() {
        return courses;
    }

    public void setCourses(Course[] courses) {
        this.courses = courses;
    }

    public double[] getGrades() {
        return grades;
    }

    public void setGrades(double[] grades) {
        this.grades = grades;
    }

    public void updateGrades(){

    }

    public double calculateStudentGPA() {
        if (grades.length == 0) {
            System.out.println("There is no any grade");
            return 0;
        }

        double sum = 0;
        for (int i = 0; i < grades.length; i++) {
            sum += grades[i];
        }
        double gpa = sum / grades.length;
        return gpa;
    }


    @Override
    public String toString() {
        return "Student's major: " + major + ", courses: " + Arrays.toString(courses) +
                ", grades: " + Arrays.toString(grades);
    }
}

/*Student (Extends Person)
Represents university students with academic attributes.
- Fields: `major`, `courses` (array), `grades` (array)
- Methods: Enroll in courses, update grades (overloaded), calculate Student GPA(yazmisam)
*/