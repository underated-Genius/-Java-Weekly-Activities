import java.util.Scanner;

public class Product {
    private String name;
    private double price;
    
    Product(String n, double p) {
        name = n;
        price = p;
    }
    
    void applyDiscount(double percent) {
        price = price - (price * percent / 100);
    }
    
    double getPrice() {
        return price;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Product p = new Product("Laptop", 1200.00);
        
        System.out.print("Enter discount %: ");
        double discount = sc.nextDouble();
        
        p.applyDiscount(discount);
        System.out.println("New price: $" + p.getPrice());
        sc.close();
    }
}
