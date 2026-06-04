package examplepredicate;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class PredicateExample {
    public static void main(String[] args) {
        /*Predicate<User> isAdult = user -> user.getAge() >= 20;
        Predicate<User> isActive = user -> user.isActive() ;
        Predicate<User>  isAname = user -> user.getName().startsWith("A");*/
        List<User> users = List.of(
                new User("Anna", 20, true),
                new User("Alex", 17, false),
                new User("Bob", 25, true),
                new User("Arzu", 30, false),
                new User("Kenan", 15, true));
       /* System.out.println("Adult Users:");
        System.out.println(filter(users,isAdult));
        System.out.println("\nActive Users:");
        System.out.println(filter(users,isActive));
        System.out.println("\nUsers with names starting with 'A':");
        System.out.println(filter(users,isAname));*/

    }
    /*public static List<User> filter(List<User> users, Predicate<User> predicate) {
        List<User> result = new ArrayList<>();
        for (User user : users){
            if(predicate.test(user)){
                result.add(user);
            }}
        return result;
    }*/






}
