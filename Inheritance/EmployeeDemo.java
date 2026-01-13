import java.util.Scanner;

class Employee {
    String name;
    double salary;
    
    Employee(String n, double s) {
        name = n;
        salary = s;
    }
    
    void show() {
        System.out.println("Name: " + name);
        System.out.println("Salary: $" + salary);
    }
}

class Lecturer extends Employee {
    String department;
    
    Lecturer(String n, double s, String d) {
        super(n, s);
        department = d;
    }
    
    void show() {
        super.show();
        System.out.println("Department: " + department);
    }
}

public class EmployeeDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter name: ");
        String name = sc.nextLine();
        
        System.out.print("Enter salary: ");
        double salary = sc.nextDouble();
        sc.nextLine();
        
        System.out.print("Enter department: ");
        String dept = sc.nextLine();
        
        Lecturer l = new Lecturer(name, salary, dept);
        l.show();
        sc.close();
    }
}
