interface Sellable {
    void displayItemDetails();
    double getPrice();
}

abstract class Product implements Sellable {
    String name, category;
    Product(String name, String category) { this.name = name; this.category = category; }
    abstract double calculateDiscount();
}

class ElectronicItem extends Product {
    double price; int warranty;
    ElectronicItem(String n, double p, int w) { super(n, "Electronics"); price = p; warranty = w; }
    public void displayItemDetails() {
        System.out.println("Electronic Item: " + name + "\nCategory: " + category +
                "\nWarranty: " + warranty + " years\nPrice before discount: ₹" + price);
    }
    public double getPrice() { return price - calculateDiscount(); }
    double calculateDiscount() { return price * 0.10; }
}

class ClothingItem extends Product {
    double price; String size;
    ClothingItem(String n, double p, String s) { super(n, "Clothing"); price = p; size = s; }
    public void displayItemDetails() {
        System.out.println("Clothing Item: " + name + "\nCategory: " + category +
                "\nSize: " + size + "\nPrice before discount: ₹" + price);
    }
    public double getPrice() { return price - calculateDiscount(); }
    double calculateDiscount() { return price * 0.20; }
}

public class assgn3_3 {
    public static void main(String[] args) {
        Product[] items = {
            new ElectronicItem("Dell Inspiron", 60000, 2),
            new ClothingItem("Nike T-Shirt", 1500, "M")
        };
        System.out.println("=== ONLINE MARKETPLACE ===");
        for (Product p : items) {
            p.displayItemDetails();
            System.out.println("Price after discount: ₹" + p.getPrice() + "\n");
        }
    }
}
