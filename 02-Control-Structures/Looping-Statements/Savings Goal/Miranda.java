import java.util.Scanner;

public class Miranda{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        
        String item = sc.nextLine();
        double price = sc.nextDouble();
        double weekly = sc.nextDouble();
        
        double saved = 0;
        int weeks = 0;
        
        while (saved < price) {
            saved += weekly;
            weeks++;
            System.out.printf("Week %d: P%.2f%n", weeks, saved);
        }
        double extra = saved - price;
        
        System.out.println("Item: " + item);
        System.out.println("Weeks Needed: " + weeks);
        System.out.printf("Extra Money: P%.2f%n", extra);
    }
}