import java.util.Scanner;

class BankAccount {
    double balance;
    
    BankAccount(double b) {
        balance = b;
    }
    
    void deposit(double amount) {
        balance += amount;
    }
}

class SavingsAccount extends BankAccount {
    SavingsAccount(double b) {
        super(b);
    }
    
    void addInterest() {
        balance += balance * 0.05;
    }
}

public class BankAccountDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter deposit: ");
        double amount = sc.nextDouble();
        
        SavingsAccount acc = new SavingsAccount(0);
        acc.deposit(amount);
        acc.addInterest();
        
        System.out.println("Balance with interest: $" + acc.balance);
        sc.close();
    }
}
