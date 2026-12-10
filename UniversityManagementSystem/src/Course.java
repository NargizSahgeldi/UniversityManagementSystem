import java.util.Arrays;
import java.util.Scanner;

public class Course {
    private String courseCode;
    private String courseName;
    private Professor professor;
    private Student[] students = new Student[0];

    public Course(String courseCode, String courseName, Professor professor) {
        this.courseCode = courseCode;
        this.courseName = courseName;
        this.professor = professor;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public Professor getProfessor() {
        return professor;
    }

    public void setProfessor(Professor professor) {
        this.professor = professor;
    }

    public Student[] getStudents() {
        return students;
    }

    public void setStudents(Student[] students) {
        this.students = students;
    }

    public void addStudents(Scanner sc, Student student) {//Yeniden baxarsan buna.AddsutdentS deyir student yox
        Student[] newStudents = Arrays.copyOf(students, students.length + 1);

        newStudents[newStudents.length - 1] = student;
        this.students = newStudents;
    }

    public void calculateCourseGPA(Student[] students) {
        double total = 0.0;

        for (int i = 0; i < students.length; i++) {
            total += students[i].calculateStudentGPA();
        }
        double gpa = total / students.length;
        System.out.println("Course gpa: " + gpa);
    }

    @Override
    public String toString() {
        return "courseCode: " + courseCode + ", courseName: " + courseName +
                ", professor: " + professor + ", students: " + Arrays.toString(students);
    }
}


/*Course
Manages academic course information and enrollment.
- Fields: `courseCode`, `courseName`, `professor`, `students` (array)
- Methods: Add students, calculate Course GPA
*/