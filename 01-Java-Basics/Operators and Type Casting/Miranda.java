public class Miranda {
    public static void main(String[] args) {
        int seconds = 4000;
        int qs1 = 85;
        int qs2 = 90;
        int qs3 = 78;
        int hours = seconds / 3600;
        int minutes = (seconds % 3600) / 60;
        int second = seconds % 60;
        
        double average = (qs1 + qs2 + qs3) / 3.0;
        
        boolean isEven = seconds % 2 == 0;
        
        System.out.println(seconds + " seconds = " + hours + " hr " + minutes + " min " + second + " sec ");
        System.out.println("Average of " + qs1 + ", " + qs2 + ", " + qs3 + " = " + average);
        System.out.printf("Is " + seconds + " even? " + isEven);
        
    }
        
}