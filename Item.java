import java.io.Serializable;

public class Item implements Serializable {
    private String name;
    private double price;  

    public Item(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public double getPrice() { return price; }
    public String getName() { return name; }

    @Override
    public String toString() {
        return name + " : " + price;
    }
}
