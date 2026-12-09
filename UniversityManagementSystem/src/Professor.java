import java.util.Arrays;

public class Professor extends Person{
    private String department;
    private String [] subjects = new String[0];

    public Professor(String name, int age, String Id, String department){
        super(name, age, Id);
        this.department = department;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String[] getSubjects() {
        return subjects;
    }

    public void setSubjects(String[] subjects) {
        this.subjects = subjects;
    }

    @Override
    public String toString() {
        return "Professor's department: " + department + ", subjects: " + Arrays.toString(subjects);
    }
}

/* Professor (Extends Person)
Represents faculty members with teaching responsibilities.
- Fields: `department`, `subjects` (array)
- Methods: Add subjects, get subject list*/