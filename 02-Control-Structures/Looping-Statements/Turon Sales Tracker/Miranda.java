import java.util.Scanner;

public class Miranda{
    public static void main(String[]args){
        final double price = 15.00;
        final int soldOut = 120;
        Scanner input = new Scanner(System.in);
        int days = input.nextInt();
        
        int total = 0;
        int soldOutDays = 0;
        for (int day = 1; day <= days; day++){
            int pieces = input.nextInt();
            System.out.println("Day " + day + ": " + pieces + " pieces");
            total += pieces;
            if (pieces >= soldOut){
                soldOutDays++;
            }
        }
        double sales = total * price;
        double average = (double) total / days;
        System.out.println("Total Pieces: " + total);
        System.out.printf("Total Sales: P%.2f%n", sales);
        System.out.printf("Average per Day: %.2f%n", average);
        System.out.printf("Sold-Out Days: %d%n", soldOutDays);
        input.close();
    }
}