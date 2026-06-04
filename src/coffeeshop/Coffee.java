package coffeeshop;

public class Coffee {
    int ID;
    String name;
    double price;
    String description;

    public Coffee(int ID, String name, double price, String description) {
        this.ID = ID;
        this.name = name;
        this.price = price;
        this.description = description;
    }

    @Override
    public String toString() {
        return name + "---" + price + "AZN" + "---" + description;
    }
}
