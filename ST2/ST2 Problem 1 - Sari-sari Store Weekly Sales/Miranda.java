import java.util.Scanner;

public class Miranda{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        
        String[] days = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};
        double[] sales = new double[7];
        
        int index = 0;
        while (index < sales.length){
            sales[index] = sc.nextDouble();
            index++;
        }
        
        for (int k = 0; k < sales.length; k++){
            System.out.printf("%s: P%.2f\n", days[k], sales[k]);
        }
        double total = getTotal(sales);
        System.out.printf("Total: P%.2f\n", total);
        
        double average = getAverage(sales);
        System.out.printf("Average: P%.2f\n", average);
        
        int bestIndex = getBestDay(sales);
        System.out.printf("Best Day: %s (P%.2f)\n", days[bestIndex], sales[bestIndex]);
        
        int below = 0;
        for (int k = 0; k < sales.length; k++){
            if (sales[k] < average){
                below = below + 1;
            }
        }
        System.out.println("Days Below Average: " + below);
        
        sc.close();
    }
    public static double getTotal(double[] sales){
        double sum = 0;
        int k = 0;
        while (k < sales.length) {
            sum = sum + sales[k];
            k++;
        }
        return sum;
    }
    public static double getAverage(double[]sales){
        double sum = getTotal(sales);
        return sum / sales.length;
    }
    public static int getBestDay(double[] sales){
        int best = 0;
        int k = 1;
        while (k < sales.length){
            if (sales[k] > sales[best]){
                best = k;
            }
            k++;
        }
        return best;
    }
}