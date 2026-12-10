import java.util.Scanner;

public class Miranda{
    public static void main(String[]args){
    Scanner sc = new Scanner(System.in);
    
    String name = sc.nextLine();
    int g1 = sc.nextInt();
    int g2 = sc.nextInt();
    int g3 = sc.nextInt();
    int g4 = sc.nextInt();
    
    double average = (g1 + g2 + g3 + g4) / 4.0;
    
    System.out.println("Name: " + name);
    System.out.printf("Average: %.2f%n", average);
    
    String descriptor;
    if(average >= 90){
        descriptor = "Outstanding";
    } else if (average >= 85){
        descriptor = "Very Satisfactory";
    } else if (average >= 80){
        descriptor = "Satisfactory";
    } else if (average >= 75){
        descriptor = "Fairly Satisfactory";
    } else {
        descriptor = "Did Not Meet Expectations";
    }
    String remarks;
    if (average >= 75){
        remarks = "Passed";
    } else {
        remarks = "Failed";
    }
    String honor;
    if (average >= 98){
        honor = "With Highest Honors";
    } else if (average >= 95){
        honor = "With High Honors";
    } else if (average >= 90){
        honor = "With Honors";
    } else {
        honor = "None";
    }
    System.out.printf("Descriptor: %s%nRemarks: %s%nHonor: %s%n", descriptor, remarks, honor);
    }
}