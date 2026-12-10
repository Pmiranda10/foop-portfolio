import java.util.Scanner;

public class Miranda{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        
        System.out.print("Name: ");
        String name = input.nextLine();
        
        System.out.print("Written Work: ");
        double writtenWork = input.nextDouble();
       
        System.out.print("Performance Task: ");
        double performanceTask = input.nextDouble();
       
        double gradeBefore = (writtenWork * 0.2) + (performanceTask * 0.5);
        double neededScore = (75 - gradeBefore) / 0.3;
        double highest = (100 * 0.3) + gradeBefore;
        
        System.out.printf("Name: %s%n", name);
        System.out.printf("Written Work: %.2f%n", writtenWork);
        System.out.printf("Performance Task: %.2f%n", performanceTask);
        System.out.printf("Grade Before Exam: %.2f%n", gradeBefore);
        System.out.printf("Exam Score Needed: %.2f%n", neededScore);
        System.out.printf("Highest Possible Grade: %.2f%n", highest);
    }
}