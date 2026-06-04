package enumpractice;

import java.util.Scanner;

public class SeasonDemo {
    static Scanner daxil = new Scanner(System.in);
    public static void main(String[] args) {
            String month = daxil.nextLine();
            switch (month) {
                case "march","april","may":
                    System.out.println(Seasons.SPRING);
                    break;
                case "december","january","february":
                    System.out.println(Seasons.WINTER);
                    break;
                case "June","july","august":
                    System.out.println(Seasons.SUMMER);
                    break;
                case "november","september","october":
                    System.out.println(Seasons.FALL);
                    break;
            }
    }
}
