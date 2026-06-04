package finaltask.secondmonth;

import java.util.Scanner;

public class CourseManagement {
    static Scanner Menyusecim = new Scanner(System.in);
    public  static void main(String[] args) {

        int menyusecim ;
        do {
            System.out.println("=== COURSE MANAGEMENT SYSTEM ===\n" +
                    "1. Log in as admin\n" +
                    "2. Log in as student\n" +
                    "3. Exit\n" +
                    "Enter your choice:");
             menyusecim = Menyusecim.nextInt();
             switch (menyusecim) {
                 case 1:

             }
        }
        while (menyusecim!=3);






    }
}
