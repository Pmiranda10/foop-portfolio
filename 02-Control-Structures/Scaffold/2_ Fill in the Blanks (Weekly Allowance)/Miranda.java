import java.util.Scanner;

public class Miranda {
    public static void main(String[]args) {
        Scanner input = new Scanner(System.in);
        String name = input.nextLine();
        final int schoolDays = 5;
        
        double weekly = input.nextDouble();
        double daily = weekly / schoolDays;
        
        System.out.println("Name: " + name);
        System.out.printf("Weekly Allowance: P%.2f%n", weekly);
        System.out.printf("Daily Allowance: P%.2f%n", daily);
        input.close();
        
    }
}