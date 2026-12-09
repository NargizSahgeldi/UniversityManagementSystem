import java.util.Arrays;

public class Course {
    private String courseCode;
    private String courseName;
    private Professor professor;
    private Student [] students = new Student[0];

    public Course(String courseCode, String courseName, Professor professor){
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

    @Override
    public String toString() {
        return  "courseCode: " + courseCode + ", courseName: " + courseName +
                ", professor: " + professor + ", students: " + Arrays.toString(students);
    }
}


/*Course
Manages academic course information and enrollment.
- Fields: `courseCode`, `courseName`, `professor`, `students` (array)
- Methods: Add students, calculate Course GPA
*/