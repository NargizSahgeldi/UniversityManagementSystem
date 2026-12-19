import java.util.Arrays;
import java.util.Scanner;

public class University {
    private String uniName;
    private Person[] people = new Person[0];
    private Course[] courses = new Course[0];

    public University(String uniName) {
        this.uniName = uniName;
    }

    public String getUniName() {
        return uniName;
    }

    public void setUniName(String uniName) {
        this.uniName = uniName;
    }

    public Person searchPersonByID(Scanner sc) {
        System.out.println("Please input person ID:");
        String inputID = sc.nextLine();

        for (int i = 0; i < people.length; i++) {
            if (inputID.equals(people[i].getId())) {
                return people[i];
            }
        }
        return null;
    }

    public Student studentRegistration(Scanner sc) {
        System.out.println("Please input student's name:");
        String stName = sc.nextLine();

        System.out.println("Please input student's age:");
        int stAge = sc.nextInt();
        sc.nextLine();

        System.out.println("Please input student's ID:");
        String stID = sc.nextLine();

        System.out.println("Please input student's major:");
        String stMajor = sc.nextLine();

        Student student = new Student(stName, stAge, stID, stMajor);
        return student;
    }

    public Professor professorRegistration(Scanner sc) {
        System.out.println("Please input professor's name:");
        String prName = sc.nextLine();

        System.out.println("Please input professor's age:");
        int prAge = sc.nextInt();
        sc.nextLine();

        System.out.println("Please input professor's id:");
        String prID = sc.nextLine();

        System.out.println("Please input professor's department:");
        String prDepartment = sc.nextLine();

        Professor professor = new Professor(prName, prAge, prID, prDepartment);
        return professor;
    }

    public void displayAllPeople() {
        if (people.length == 0) {
            System.out.println("There is no any person");
            return;
        }
        System.out.println("All people:");
        for (int i = 0; i < people.length; i++) {
            System.out.println(people[i] + " ");
        }
    }

    public void addPeople(Scanner sc) {
        System.out.println("How many people would you like to add?");
        int personCount = sc.nextInt();
        sc.nextLine();

        Person[] newPeople = new Person[people.length + personCount];

        for (int i = 0; i < people.length; i++) {
            newPeople[i] = people[i];
        }

        for (int i = people.length; i < newPeople.length; i++) {
            while (true) {
                System.out.println("Which person would you like to add?Student or Professor:");
                String choice = sc.nextLine();

                if (choice.equalsIgnoreCase("Student") ||
                        choice.equalsIgnoreCase("Professor")) {
                    Person person = searchPersonByID(sc);

                    if (person != null) {
                        System.out.println("This person already exits");
                        continue;
                    }

                    if (choice.equalsIgnoreCase("Student")) {
                        newPeople[i] = studentRegistration(sc);
                        break;
                    } else if (choice.equalsIgnoreCase("Professor")) {
                        newPeople[i] = professorRegistration(sc);
                        break;
                    }
                } else {
                    System.out.println("There is no such choice.Please input Student or Professor");
                }
            }
        }
        this.people = newPeople;
    }

    public Course searchCourseByCourseCode(String courseCode) {

        for (int i = 0; i < courses.length; i++) {
            if (courseCode.equals(courses[i].getCourseCode())) {
                return courses[i];
            }
        }
        return null;
    }

    public Course courseDetails(Scanner sc){
        System.out.println("Please input course code:");
        String inputCourseCode = sc.nextLine();

        System.out.println("Please input course name:");
        String inputCourseName = sc.nextLine();

        System.out.println("Please input Professor id:");
        String professorId = sc.nextLine();


    }

    public void addCourses(Scanner sc){
        System.out.println("How many courses would you like to add?");
        int courseCount = sc.nextInt();
        sc.nextLine();

        Course [] newCourses = new Course[courses.length + courseCount];

        for (int i = 0; i <courses.length; i++){
            newCourses[i] = courses[i];
        }

        for (int i = courses.length;i < newCourses.length;i++){
            Course course = searchCourseByCourseCode(sc);

            if(course != null){
                System.out.println("The course with this course code already exits");
            }
            newCourses[i] = courseDetails(sc);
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
- Methods: Add people/courses, display all people +, search by ID/course code +
*/