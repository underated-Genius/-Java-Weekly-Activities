public class CoffeeOrder {
    String size;
    double price;
    
    CoffeeOrder(String s, double p) {
        size = s;
        price = p;
    }
    
    void show() {
        System.out.println("Size: " + size + ", Price: $" + price);
    }
    
    public static void main(String[] args) {
        CoffeeOrder order1 = new CoffeeOrder("Medium", 4.50);
        CoffeeOrder order2 = new CoffeeOrder("Large", 5.75);
        
        order1.show();
        order2.show();
    }
}
