package coffeeshop;

import java.util.ArrayList;

public class Order extends CoffeeShopMain {
      private static ArrayList<Object> MyOrder = new ArrayList<Object>();
      static String MasaOrder;

      public void setMasaOrder(String masaOrder) {
            MasaOrder = masaOrder;
      }

      public ArrayList<Object> getOrderItems() {
            return MyOrder;
      }

      public void setOrderItems(ArrayList<Object> orderItems) {
            MyOrder = orderItems;
      }
      public static void showOrders() {
            System.out.printf("=== Orders for table %s ===\n", MasaOrder);
            for(int i=0;i<MyOrder.size();i++){
                    System.out.println(MyOrder.get(i));
            }
            System.out.println("==============================\n" +
                    "Total Bill: " + HESAB + " AZN");
      }

}
