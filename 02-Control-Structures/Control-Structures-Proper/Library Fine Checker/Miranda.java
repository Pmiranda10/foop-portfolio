import java.util.Scanner;

public class Miranda {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        
        String borrower = sc.nextLine();
        char type = sc.next().charAt(0);
        int daysDue = sc.nextInt();
        
        double rate;
        if (type == 'R'){
            rate = 20.00;
        } else if (type == 'F'){
            rate = 10.00;
        } else {
            rate = 5.00;
        }
        double fine = daysDue * rate;
        
        String status;
        if (fine >= 100.00){
            status = "Suspended";
        } else {
            status = "Allowed";
        }
        System.out.printf("Borrower: %s%nDays Overdue: %d%nFine: P%.2f%nBorrowing: %s%n", borrower, daysDue, fine, status);
    }
}