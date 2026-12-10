import java.util.Scanner;

public class Miranda{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        
        final double fee = 350.00;
        
        int students = sc.nextInt();
        
        int fullyPaid = 0;
        int partial = 0;
        int unPaid = 0;
        double collected = 0;
        
        for (int paid = 1; paid <= students; paid++){
            double amount = sc.nextDouble();
            
            if (amount < 0){
                System.out.printf("Student %d: Invalid amount%n", paid);
            } else if (amount >= fee){
                System.out.printf("Student %d: P%.2f Fully Paid%n", paid, amount);
                collected += amount;
                fullyPaid++;
            } else if (amount > 0){
                System.out.printf("Student %d: P%.2f Partial%n", paid, amount);
                collected += amount;
                partial++;
            } else {
                System.out.printf("Student %d: P%.2f Unpaid%n", paid, amount);
                unPaid++;
            }
        }
        double remaining = students * fee - collected;
        
        System.out.printf("Fully Paid: %d%nPartial: %d%nUnpaid: %d%nTotal Collected: P%.2f%nRemaining Balance: P%.2f%n", fullyPaid, partial, unPaid, collected, remaining); 
    }
}