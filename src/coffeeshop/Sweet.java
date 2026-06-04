package coffeeshop;

public class Sweet {
    int ID;
    String name;
    double price;
    int calori;
    String description;

    public Sweet(int ID, String name, double price, int calori, String description) {
        this.ID = ID;
        this.name = name;
        this.price = price;
        this.calori = calori;
        this.description = description;
    }

    @Override
    public String toString() {
        return name + "---" + price + "AZN" + "---" + description;
    }
}
