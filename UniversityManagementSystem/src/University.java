import java.util.Arrays;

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