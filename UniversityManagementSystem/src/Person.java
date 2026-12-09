import java.util.Objects;

public abstract class Person {
    private String name;
    private int age;
    private String Id;

    public Person(String name, int age, String Id){
        this.name = name;
        this.age = age;
        this.Id = Id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getId() {
        return Id;
    }

    public void setId(String id) {
        Id = id;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        Person person = (Person) o;
        return age == person.age && Objects.equals(name, person.name) && Objects.equals(Id, person.Id);
    }

    @Override
    public int hashCode() {
        int result = Objects.hashCode(name);
        result = 31 * result + age;
        result = 31 * result + Objects.hashCode(Id);
        return result;
    }

    @Override
    public String toString() {
        return "name: " + name +", age: " + age + ", Id: " + Id;
    }

}

/*# Person
Base class for all individuals in the university system.
- Fields: `name`, `age`, `id`
- Methods: Getters/setters, `toString`, `equals`*/