package coffeeshop;

import java.util.ArrayList;
import java.util.Scanner;

public class CoffeeShopMain {
    static ArrayList<Object> orderItems = new ArrayList<Object>(100);
    static Scanner secim = new Scanner(System.in);
    static double HESAB;
    static {
        System.out.println("Welcome! Please enter your table number:");
    }
    public static void masaNoGoster(int masaNo){
        Order MasaNo = new Order();
        MasaNo.setMasaOrder("" + masaNo);
    }
    public static void masaset(){
        int masaNo = secim.nextInt();
        masaNoGoster(masaNo);
    }
    public static void main(String[] args) {
        masaset();
        int menyuSecim;
        do {
        System.out.println("=== COFFEE SHOP MENU ===\n" +
                "1. Place an order\n" +
                "2. Show total bill\n" +
                "3. Request the bill\n" +
                "4. Exit\n" +
                "Enter your choice:");
        menyuSecim = secim.nextInt();
        switch (menyuSecim) {
            case 1:
                sifarisEt();
                break;
            case 2:
                umumiHesabiGoster();
                break;
            case 3:
                hesabIste();
                break;
            case 4:
                System.out.println("Exited. Thank you!");
                break;
            default:
                System.out.println("Please make a valid choice.");
        }} while (menyuSecim != 4);
    }
    public static void sifarisEt() {
        int coffeSecim;
        do {
            System.out.println("--- COFFEES ---\n" +
                    "1. Espresso - 3.0 AZN\n" +
                    "2. Cappuccino - 4.5 AZN\n" +
                    "3. Latte - 4.0 AZN\n" +
                    "4. Americano - 3.5 AZN\n" +
                    "\n" +
                    "--- SWEETS ---\n" +
                    "5. Cheesecake - 6.0 AZN\n" +
                    "6. Brownie - 5.0 AZN\n" +
                    "7. Croissant - 3.0 AZN\n" +
                    "8. Donut - 2.5 AZN\n" +
                    "Enter 0 to finish the order and return to the menu\n" +
                    "Enter your choice:");
            coffeSecim = secim.nextInt();
            switch (coffeSecim) {
                case 1:
                    Coffee Espresso = new Coffee(1,"Espresso",33.0,"Strong and rich coffee");
                    orderItems.add(Espresso);
                    HESAB=HESAB+Espresso.price;
                    break;
                case 2:
                    Coffee Cappuccino = new Coffee(2,"Cappuccino",4.50,"Coffee with milk foam");
                    orderItems.add(Cappuccino);
                    HESAB=HESAB+Cappuccino.price;
                    break;
                case 3:
                    Coffee Latte = new Coffee(3,"Latte",4.0,"Milk and coffee blend");
                    orderItems.add(Latte);
                    HESAB=HESAB+Latte.price;
                    break;
                case 4:
                    Coffee Americano = new Coffee(4,"Americano",3.50,"Light coffee");
                    orderItems.add(Americano);
                    HESAB=HESAB+Americano.price;
                    break;
                case 5:
                    Sweet Cheesecake = new Sweet(5,"Cheesecake",6.0,340,"Soft and tasty cream cheese cake");
                    orderItems.add(Cheesecake);
                    HESAB=HESAB+Cheesecake.price;
                    break;
                case 6:
                    Sweet Brownie = new Sweet(6, "Brownie", 5.0, 310, "Dark chocolate cake slice with a moist center");
                    orderItems.add(Brownie);
                    HESAB=HESAB+Brownie.price;
                    break;
                case 7:
                    Sweet Croissant = new Sweet(7, "Croissant", 3.0, 260, "Buttery layered French pastry");
                    orderItems.add(Croissant);
                    HESAB=HESAB+Croissant.price;
                    break;
                case 8:
                    Sweet Donut = new Sweet(8, "Donut", 2.5, 280, "Fried ring pastry with powdered sugar");
                    orderItems.add(Donut);
                    HESAB=HESAB+Donut.price;
                    break;
                case 0:
                    System.out.println("Order completed. Returning to the menu.");
                    break;
                default:
                    System.out.println("Please make a valid choice.");}}
        while (coffeSecim!=0);
        Order SendOrder =new Order();
        for(int i=0;i<orderItems.size();i++){
            SendOrder.setOrderItems(orderItems);
        }
    }
    public static  void umumiHesabiGoster() {
        if(orderItems.size()==0){
            System.out.println("The cart is empty. Please place an order first.");}
        else
        Order.showOrders();
    }
    public static  void hesabIste() {


        Order.showOrders();
        System.out.println("Thank you, we hope to see you again!");
        orderItems.clear();
        HESAB=0;
        String a =null;
        Order.MasaOrder=a;
    }
}
