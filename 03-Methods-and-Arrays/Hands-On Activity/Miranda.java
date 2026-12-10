import java.util.Scanner;

public class Miranda{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        
        int[] number = new int[5];
        
        for(int i = 0; i < number.length; i++){
            number[i] = sc.nextInt();
        }
        System.out.println("Your favorite numbers are:");
        
        for(int i = 0; i < number.length; i++){
            System.out.println("Number " + (i + 1) + ": " + number[i]);
        }
        sc.close();
    }
}