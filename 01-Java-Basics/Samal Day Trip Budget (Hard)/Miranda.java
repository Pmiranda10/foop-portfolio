import java.util.Scanner;

public class Miranda{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        String name = sc.nextLine();
        int person = sc.nextInt();
        int time = sc.nextInt();
        int budget = sc.nextInt();
        
        int travelh = time / 60;
        int travelm = time % 60;
        
        double fare = (person * 30) * 2;
        double entrance = person * 150;
        double cottage = 1500;
        double cost = (fare + entrance + cottage);
        double pPerson = (double)cost / person;
        boolean wBudget = budget >=pPerson;
        
        System.out.println("Day Trip to \"Island Garden City of Samal\"");
        System.out.printf("Leader: %s%n", name);
        System.out.printf("Group Size: %d%n", person);
        System.out.printf("%-14s%12s%n", "Item", "Amount (P)");
        System.out.printf("%-14s%12.2f%n", "Boat Fare", fare);
        System.out.printf("%-14s%12.2f%n", "Entrance Fee", entrance);
        System.out.printf("%-14s%12.2f%n", "Cottage", cottage);
        System.out.printf("%-14s%12.2f%n", "Total", cost);
        System.out.printf("%-14s%12.2f%n", "Per Person", pPerson);
        System.out.println("Travel Time: " + travelh + " hr" + travelm + " min");
        System.out.printf("%-14s%b%n", "Within Budget: ", wBudget);
    }
}