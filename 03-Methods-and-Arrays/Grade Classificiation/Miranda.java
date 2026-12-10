import java.util.Scanner;

public class Miranda{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        
        System.out.print("How many grades will you input? ");
        int n = sc.nextInt();
        
        int[] grades = new int[n];
        
        for (int i = 0; i < grades.length; i++){
            System.out.print("Enter grade " + (i + 1) + ": ");
            grades[i] = sc.nextInt();
        }
        System.out.println("Results:");
        System.out.println("Pass: " + countPassed(grades));
        System.out.println("Fail: " + countFailed(grades));
        
        sc.close();
    }
    public static int countPassed(int[]grades){
        int count = 0;
        
        for (int grade : grades){
            if(grade >= 75){
                count++;
            }
        }
        return count;
    }
    public static int countFailed(int[]grades){
        int count = 0;
        for (int grade : grades){
            if (grade < 75){
                count++;
            }
        }
        return count;
    }
}