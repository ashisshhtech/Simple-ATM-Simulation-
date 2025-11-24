import java.util.Scanner; 
 
public class ATM { 
    static double balance = 1000.00; // initial balance 
 
    static void checkBalance() { 
        System.out.println("Your current balance: $" + balance); 
    } 
 
    static void deposit(double amount) { 
        if (amount <= 0) { 
            System.out.println("Deposit amount must be positive!"); 
            return; 
        } 
        balance += amount; 
        System.out.println("Successfully deposited $" + amount); 
        System.out.println("New balance: $" + balance); 
    } 
 
    static void withdraw(double amount) { 
        if (amount <= 0) { 
            System.out.println("Withdrawal amount must be positive!"); 
            return; 
        } 
        if (amount > balance) { 
            System.out.println("Insufficient balance!"); 
            return; 
        } 
        balance -= amount; 
        System.out.println("Successfully withdrawn $" + amount); 
        System.out.println("Remaining balance: $" + balance); 
    } 
 
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        int choice; 
 
        System.out.println("=== Simple ATM Simulation ==="); 
 
        while (true) { 
            System.out.println("\n1. Check Balance"); 
            System.out.println("2. Deposit Money"); 
            System.out.println("3. Withdraw Money"); 
            System.out.println("4. Exit"); 
            System.out.print("Enter your choice: "); 
 
            choice = sc.nextInt(); 
 
            switch (choice) { 
                case 1: 
                    checkBalance(); 
                    break; 
 
                case 2: 
                    System.out.print("Enter deposit amount: "); 
                    double depositAmount = sc.nextDouble(); 
                    deposit(depositAmount); 
                    break; 
 
                case 3: 
                    System.out.print("Enter withdrawal amount: "); 
                    double withdrawAmount = sc.nextDouble(); 
                    withdraw(withdrawAmount); 
                    break; 
 
                case 4: 
                    System.out.println("Thank you for using the ATM!"); 
                    sc.close(); 
                    return; // exit the program 
 
                default: 
                    System.out.println("Invalid choice! Please try again."); 
            } 
        } 
    } 
}
