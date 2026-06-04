package lambda_exercises;
import lambda_exercises.db.Person;

import java.util.List;
import java.util.function.Predicate;

public class LambdaExercises {
    public static void main(String[] args) {
       task4();

    }
    public static void task1() {
        List<Integer> list = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15);
        list.stream().filter(a -> a%2==0).forEach((a) -> System.out.println(a));
    }
    public static void  task2() {
        List<String> list = List.of("apple", "", "avocado", "grape", "", "orange");
        Predicate<String> Isempty = (a) -> a.isEmpty();
        list.stream().filter(Isempty).forEach((a) -> System.out.println(a));
    }

    public static void task3() {
        Person.addPerson.stream().
                filter(p -> p.getAge() >= 18)
                .forEach(p -> {
                    p.setAdult(true);
                    System.out.println(p);
                });
    }
    public static void task4 (){

    }
}
