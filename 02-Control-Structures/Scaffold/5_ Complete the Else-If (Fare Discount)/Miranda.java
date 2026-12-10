import java.util.Scanner;

public class Miranda {
    public static void main(String[]args) {
        final double minimumFare = 13.00;
        final double discount = 0.20;
        
        Scanner input = new Scanner(System.in);
        char type = input.next().charAt(0);
        double fare;
        if (type == 'S') {
            System.out.println("Passenger: Student");
            fare = minimumFare - minimumFare * discount;
        } 
        else if (type == 'C') {
            System.out.println("Passenger: Senior Citizen");
            fare = minimumFare - minimumFare * discount;
        } 
        else if (type == 'P') {
            System.out.println("Passenger: PWD");
            fare = minimumFare - minimumFare * discount;
        }
        else {
            System.out.println("Passenger: Regular");
            fare = minimumFare;
        }
        System.out.printf("Fare: P%.2f%n", fare);
        input.close ();
    }
}