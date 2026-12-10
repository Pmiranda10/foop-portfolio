import java.util.Scanner;

public class Miranda{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        final double minFare = 13.00;
        final double perkm = 1.80;
        final double discount = 0.20;
        int passengers = sc.nextInt();
        double total = 0.0;
        
        for (int ppl = 1; ppl <= passengers; ppl++){
            char type = sc.next().charAt(0);
            double distance = sc.nextDouble();
            
            double base;
            if(distance <= 4.0){
                base = minFare;
            } else {
                base = minFare + (distance - 4.0) * perkm;
            }
            double fFare;
            if (type == 'S' || type == 'C' || type == 'P'){
                fFare = base - base *discount;
            } else {
                fFare = base;
            }
            String tName;
            if ( type == 'S'){
                tName = "Student";
            } else if (type == 'C'){
                tName = "Senior Citizen";
            } else if (type == 'P'){
                tName = "PWD";
            } else{
                tName = "Regular";
            }
            total += fFare;
            System.out.printf("Passenger %d: %s, %.1f km, P%.2f\n", ppl, tName, distance, fFare);
        }
        System.out.printf("Total Fare: P%.2f\n", total);
    }
}