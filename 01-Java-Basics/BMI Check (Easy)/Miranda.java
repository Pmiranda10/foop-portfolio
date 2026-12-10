import java.util.Scanner;

public class Miranda {
    public static void main(String[]args) {
        Scanner input = new Scanner(System.in);
        final double NORMAL = 18.5;
        final double OVERWEIGHT = 25.0;
       
        String name = input.nextLine();
        double weight = input.nextDouble();
        double heightCentimeters = input.nextDouble();
        
        double heightMeters = heightCentimeters / 100;
        double bmi = weight / (heightMeters * heightMeters);
        boolean normal = bmi >= NORMAL && bmi < OVERWEIGHT;
        
        System.out.printf("Name: %s%nWeight: %.2f kg%nHeight: %.2f m%nBMI: %.2f%nNormal BMI: %b%n", name, weight, heightMeters, bmi, normal);
        
    }
}