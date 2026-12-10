import java.util.Scanner;

public class Miranda{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        
        double balance = sc.nextDouble();
        int choice;
        
        do{
            choice = sc.nextInt();
            
            if (choice == 1){
                double amount = sc.nextDouble();
                balance += amount;
                System.out.printf("Cash In: P%.2f | Balance: P%.2f%n", amount, balance);
            }
        else if (choice == 2) {
            double amount = sc.nextDouble();
            if (balance >= amount){
                balance -= amount;
                System.out.printf("Payment: P%.2f | Balance: P%.2f%n", amount, balance);
            } else {
            System.out.println("Payment declined. Not enough balance.");
            }
        } 
        else if (choice == 3) {
            System.out.printf("Balance: P%.2f%n", balance);
        }
        else if (choice == 4){
            System.out.println("Thank you!");
        }
        else {
            System.out.println("Invalid choice.");
        }
        }
        while(choice != 4);
        
        System.out.printf("Final Balance: P%.2f%n", balance);
    }
}