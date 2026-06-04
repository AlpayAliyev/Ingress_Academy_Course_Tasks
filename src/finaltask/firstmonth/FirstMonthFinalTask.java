package finaltask.firstmonth;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class FirstMonthFinalTask {
    static int BAL = 0;
    static int d;
    static int e;

    public static void main(String[] args) {
        stage_1();
        stage_2();
        stage_3();
        System.out.println("Final score:" + BAL);
    }

    public static void removeDuplicatesElements(ArrayList<Integer> oxsarSilenlist) {
        ArrayList<Integer> lazimliElement = new ArrayList<>();
        for (int element : oxsarSilenlist) {
            if (!lazimliElement.contains(element)) {
                lazimliElement.add(element);
            }
        }
        oxsarSilenlist.clear();
        oxsarSilenlist.addAll(lazimliElement);
    }  // This method filters the given list by removing duplicates.

    public static void stage_1() {

        System.out.println("The game has 3 stages \n" +
                "Stage 1 starts");
        Scanner texmin1 = new Scanner(System.in);
        Random rand1_5 = new Random();
        int a = rand1_5.nextInt(1, 6);
        System.out.println(
                "You have 3 chances \n" +
                        "Guess correctly on the 1st attempt to earn 100 points\n" +
                        "Guess correctly on the 2nd attempt to earn 70 points\n" +
                        "Guess correctly on the 3rd attempt to earn 50 points\n" +
                        "If you cannot guess in 3 attempts, you earn 0 points\n" +
                        "Enter a number between 1 and 5");
        for (int i = 1; i < 4; i++) {
            int b = texmin1.nextInt();
            if (b < 0 || b > 6) System.out.println("Enter a valid number");
            if (b == a) {
                switch (i) {
                    case 1:
                        System.out.println("Congratulations, you earned 100 points\n");
                        BAL += 100;
                        break;
                    case 2:
                        System.out.println("Congratulations, you earned 70 points");
                        BAL += 70;
                        break;
                    case 3:
                        System.out.println("Congratulations, you earned 50 points");
                        BAL += 50;
                        break;
                    default:
                }
            }
            if (b == a) {
                break;
            }
            if (i < 3 & a != b) System.out.println("Try again");
            if (a != b & i == 3) System.out.println("Your guessing chances are over. You did not earn points");
        }
    }

    public static void stage_2() {
        System.out.println("Stage 2: choose and solve 4 math expressions\n" +
                "Each correct solution earns 25 points\n" +
                "Wrong answers do not remove points\n" +
                "You cannot choose the same math expression twice\n" +
                "1----(12/3)+(4*2)-5\n" +
                "2----18-(6+3)*2/3\n" +
                "3----(9-3)*(2+1)/3\n" +
                "4----25/(4+5/5)\n" +
                "5----(7*2)-(3+4/2)\n" +
                "6----(10-2*3)+(6/2)\n" +
                "7----(8+12/3)-(5*2-4)\n" +
                "8----((15-9)/3+2)*2\n" +
                "9----(20/(2*2))+(3*(4-1))\n" +
                "10---((6+4)/2)*((8/4)+1)");
        Scanner texminScanner = new Scanner(System.in);
        ArrayList<Integer> secimList = new ArrayList<Integer>();
        ArrayList<Integer> limitList = new ArrayList<Integer>();
        int[] Cavablar = {7, 12, 6, 5, 9, 7, 6, 8, 14, 15};
        while (secimList.size() < 4 & limitList.size() < 21) {
            System.out.println("Enter the question number");
            int daxilSecim = texminScanner.nextInt();
            if (secimList.contains(daxilSecim) || daxilSecim <= 0 || daxilSecim > 11) {
                System.out.println("Invalid choice. The same math expression cannot be selected twice. Check the question number");
                limitList.add(daxilSecim);
            } else {
                System.out.println("Enter the answer for the selected question");
                int cavabSecim = texminScanner.nextInt();
                if (cavabSecim == Cavablar[daxilSecim - 1]) {
                    System.out.println("The answer is correct. You earned 25 points");
                    BAL += 25;
                    secimList.add(daxilSecim);
                } else {
                    System.out.println("The answer is wrong. Try again");
                    secimList.add(daxilSecim);
                    removeDuplicatesElements(secimList);
                }
            }
        }
        System.out.println("Stage 2 is finished ");


    }

    public static void stage_3() {
        System.out.println("Stage 3 starts\n" +
                "You must roll the dice 3 times\n" +
                "An opponent will roll at the same time. Whoever has the larger total earns 100 points");
        Random zer = new Random();
        Scanner ZerScanner = new Scanner(System.in);
        ArrayList userList = new ArrayList();
        ArrayList kompList = new ArrayList();
        for (int i = 0; i < 3; ) {
            System.out.println("Enter + to roll the dice");
            String zerTulla = ZerScanner.nextLine();
            if (zerTulla.equals("+")) {
                int zerSecim = zer.nextInt(9) + 1;
                System.out.println("User " + zerSecim);
                userList.add(zerSecim);
                d += zerSecim;
                int b = zer.nextInt(9) + 1;
                System.out.println("comp " + b);
                e += b;
                kompList.add(b);
                i++;
            } else {
                System.out.println("Invalid command");
            }
        }

        System.out.println("Your dice rolls are:" + userList + " dice total=" + d);
        System.out.println("The computer's dice rolls are:" + kompList + " dice total=" + e);
        if (d > e) {
            System.out.println("You won the game and earned 100 points");
            BAL += 100;
        } else if (d < e) {
            System.out.println("The game is over. You did not earn points");
        } else {
            System.out.println("Draw. You did not earn points");
        }
    }
}
