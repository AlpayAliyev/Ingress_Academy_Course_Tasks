package lambda_exercises.db;
import java.util.List;

public class Person {
   int age;
   String name;
   boolean IsAdult;

    public Person(int age, String name) {
        this.age = age;
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isAdult() {
        return IsAdult;
    }

    public void setAdult(boolean adult) {
        IsAdult = adult;
    }

    @Override
    public String toString() {
        return "Person " + "age=" + age + "  name=" + name + "  IsAdult=" + IsAdult;
    }
     public static List<Person> addPerson = List.of(new Person(13, "Akif"),
                new Person(25, "Alpay"),
                new Person(33, "Samir"),
                new Person(16,"Mehemmed"),
                new Person(56,"Faiq"),
                new Person(17,"Efqan"),
                new Person(19,"Serdar"),
                new Person(41,"Miri"));


}
