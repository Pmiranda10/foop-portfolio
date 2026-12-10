import java.util.Scanner;

public class Miranda{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        double price = sc.nextDouble();
        int stock = sc.nextInt();
        double newPrice = sc.nextDouble();
        CoopItem coop = new CoopItem(name, price, stock);
        
        coop.showInfo();
        coop.setPrice(newPrice);
        System.out.println("After price update:");
        coop.showInfo();
    }
}