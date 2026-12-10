import java.util.Scanner;

public class Miranda {
    public static void main (String[]args) {
    Scanner input = new Scanner(System.in);
    final double COST = 285.00;
    
    int shirts = input.nextInt();
    input.nextLine();
    String name = input.nextLine();
    char size = input.next().charAt(0);
    double paid = input.nextDouble();
    
    int packs = shirts / 5;
    int loose = shirts % 5;
    double total = shirts * COST;
    double balance = total - paid;
    int percent = (int) ((paid / total) * 100);
    boolean fullyPaid = paid >= total;
    
    System.out.printf("Buyer: %s%n", name);
    System.out.printf("Size: %c%n", size);
    System.out.printf("Shirts: %d%n", shirts);
    System.out.printf("Packs of 5: %d%n", packs);
    System.out.printf("Loose Shirts: %d%n", loose);
    System.out.printf("Total Cost: P%.2f%n", total);
    System.out.printf("Amount Paid: P%.2f%n", paid);
    System.out.printf("Balance: P%.2f%n", balance);
    System.out.printf("Percent Paid: %d%%%n", percent);
    System.out.printf("Fully Paid: %b%n", fullyPaid);
    }
}