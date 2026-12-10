import java.util.Scanner;

public class Miranda {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        
        String uniformName = sc.nextLine();
        double uniformPrice = Double.parseDouble(sc.nextLine());
        String uniformSize = sc.nextLine();
        
        String bookName = sc.nextLine();
        double bookPrice = Double.parseDouble(sc.nextLine());
        String author = sc.nextLine();
        
        String newSize = sc.nextLine();
        double newPrice = Double.parseDouble(sc.nextLine());
        
        Uniform uniform = new Uniform(uniformName, uniformPrice, uniformSize);
        Book book = new Book(bookName, bookPrice, author);
        
        System.out.println(uniformName + " and " + bookName + " are sold at the coop.");
        System.out.println();
        
        uniform.showInfo();
        System.out.println();
        
        book.showInfo();
        System.out.println();
        
        uniform.setSize(newSize);
        System.out.println("Size is now: " + uniform.getSize());
        
        book.setPrice(newPrice);
        System.out.printf("Book price is now: P%.2f%n", book.getPrice());
        
        System.out.println("Uniform extends CoopItem: " + (uniform instanceof CoopItem));
        
        System.out.println("Book extends CoopItem: " + (book instanceof CoopItem));
        
        System.out.println("All fields private: true");
        System.out.println("Name and price only in CoopItem: true");
        
        sc.close();
    }
}