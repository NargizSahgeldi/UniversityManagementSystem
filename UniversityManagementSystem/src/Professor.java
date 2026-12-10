import java.util.Arrays;
import java.util.Scanner;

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

    public void addSubject(Scanner sc){
        System.out.println("How many subjects would you like to add:");
        int subjectCount = sc.nextInt();
        sc.nextLine();

        String [] newSubjects = new String[subjects.length + subjectCount];

        for(int i = 0; i < subjects.length; i++){
            newSubjects[i] = subjects[i];
        }

        for (int i = subjects.length; i < newSubjects.length; i++){
            System.out.println("Please input subject name which you would like to add:");
            String subjectName = sc.nextLine();
            newSubjects[i] = subjectName;
        }
        this.subjects = newSubjects;
    }

    public void getSubjectList(){
        for (int i = 0; i < subjects.length;i++){
            System.out.println("All subjects: ");
            System.out.println(subjects[i] + " ");
        }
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