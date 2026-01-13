class Vehicle {
    String brand;
    int year;
    
    Vehicle(String b, int y) {
        brand = b;
        year = y;
    }
}

class Car extends Vehicle {
    int seats;
    
    Car(String b, int y, int s) {
        super(b, y);
        seats = s;
    }
    
    void show() {
        System.out.println("Brand: " + brand);
        System.out.println("Year: " + year);
        System.out.println("Seats: " + seats);
    }
}

public class VehicleDemo {
    public static void main(String[] args) {
        Car myCar = new Car("Toyota", 2022, 5);
        myCar.show();
    }
}
