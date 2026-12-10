import java.util.Scanner;

public class Miranda{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        
        String plate = sc.nextLine();
        String type = sc.next();
        int hours = sc.nextInt();
        
        String vehicle;
        double firstRate;
        double extraRate;
        
        switch (type){
            case "C":
                vehicle = "Car";
                firstRate = 50.00;
                extraRate = 20.00;
                break;
                case "M": 
                    vehicle = "Motorcycle";
                    firstRate = 30.00;
                    extraRate = 10.00;
                    break;
                    default:
                    System.out.println("Invalid vehicle type.");
                    return;
        }
        double parkingFee = firstRate;
        if (hours > 3){
            parkingFee += (hours - 3) * extraRate;
        }
        double overnightFee = 0;
        if (hours > 12){
            overnightFee += 150.00;
        }
        double total = parkingFee + overnightFee;
        
        System.out.printf("Plate Number: %s%nVehicle: %s%nHours Parked: %d%nParking Fee: P%.2f%nOvernight Fee: P%.2f%nTotal: P%.2f%n", plate, vehicle, hours, parkingFee, overnightFee, total);
    }
}