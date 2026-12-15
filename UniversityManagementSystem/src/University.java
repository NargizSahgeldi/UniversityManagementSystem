import java.util.Arrays;
import java.util.Scanner;

public class University {
    private String uniName;
    private Person [] people = new Person[0];
    private Course [] courses = new Course[0];

    public University(String uniName){
        this.uniName = uniName;
    }

    public String getUniName() {
        return uniName;
    }

    public void setUniName(String uniName) {
        this.uniName = uniName;
    }

    public Person searchBYID(Scanner sc){
        System.out.println("Please input person ID:");
        String inputID = sc.nextLine();

        for (int i = 0; i < people.length; i++){
            if (inputID.equals(people[i].getId())){
                return people[i];
            }
        }return null;
    }

    public Course searchCourseByCourseCode(Scanner sc){
        System.out.println("Please input course code:");
        String inputCourseCode = sc.nextLine();


        for (int i = 0; i < courses.length; i++){
            if (inputCourseCode.equals(courses[i].getCourseCode())){
                return courses[i];
            }
        }
        return null;
    }

    public void displayAllPeople(){
        if(people.length == 0){
            System.out.println("There is no any person");
            return;
        }
        for (int i = 0; i < people.length; i++){
            System.out.println("All people:");
            System.out.println(people[i] + " ");
        }
    }
    @Override
    public String toString() {
        return "University name: " + uniName + ", people: " + Arrays.toString(people) +
                ", courses: " + Arrays.toString(courses);
    }
}

/*University
Central management class coordinating the entire system.
- Fields: `name`, `people` (array), `courses` (array)
- Methods: Add people/courses, display all people, search by ID/course code
*/