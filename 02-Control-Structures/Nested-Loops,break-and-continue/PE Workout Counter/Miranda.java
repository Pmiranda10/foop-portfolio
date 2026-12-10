import java.util.Scanner;

public class Miranda {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        
        String name = sc.nextLine();
        int sets = sc.nextInt();
        int reps = sc.nextInt();
        
        System.out.println("Exercise: " + name);
        
        for(int rep = 1; rep <= sets; rep++) {
            System.out.print("Set " + rep + ":");
            for(int set = 1; set <= reps; set++){
                System.out.print(" " + set);
            }
            System.out.println();
        }
        System.out.println("Total Reps: " + (sets * reps));
    }
}