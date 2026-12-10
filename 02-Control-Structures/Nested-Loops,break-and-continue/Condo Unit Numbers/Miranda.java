import java.util.Scanner;

public class Miranda{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        
        int first = sc.nextInt();
        int second = sc.nextInt();
        int unitsFloor = sc.nextInt();
        
        int totalUnits = 0;  
        
        for (int floor = first; floor <= second; floor++){
            if (floor == 13) {
                continue;
            }
            System.out.print("Floor " + floor + ":");
            for (int unit = 1; unit <= unitsFloor; unit++){
                System.out.print(" " + (floor * 100 + unit));
                totalUnits++;
            }
            System.out.println();
        }
        System.out.println("Total Units: " + totalUnits);
        sc.close();
    
    }
}