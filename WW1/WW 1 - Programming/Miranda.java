import java.util.Scanner;

public class Miranda{
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);
        
        final double REFILL_PRICE = 25.00;
        final double LITERS_PER_CONTAINER = 18.9;
        final int CONTAINERS_PER_TRIP = 6;
        
        int containers = sc.nextInt();
        sc.nextLine();
        String name = sc.nextLine();
        double cash = sc.nextDouble();
        
        int waterDelivered = (int) (containers * LITERS_PER_CONTAINER);
        int fullTrip = containers / CONTAINERS_PER_TRIP;
        int extraContainers = containers / CONTAINERS_PER_TRIP;
        double totalCost = containers % CONTAINERS_PER_TRIP;
        double total = containers * REFILL_PRICE;
        double change = cash - total; 
        boolean exactPayment = cash == total;
        
        System.out.printf("Costumer: %s%n", name);
        System.out.printf("Containers: %s%n", containers);
        System.out.printf("Water Delivered: %d liters%n", waterDelivered);
        System.out.printf("Full Trips: %d%n", fullTrip);
        System.out.printf("Extra Containers: %d%n", extraContainers);
        System.out.printf("Total Cost: %.2f%n", totalCost);
        System.out.printf("Cash: P%.2f%n", cash);
        System.out.printf("Change: P%.2f%n", change);
        System.out.printf("Exact Payment: %b", exactPayment);
    }
}