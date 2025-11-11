
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Write your program here -- consider breaking the program into 
        // multiple classes.
        Points pointList = new Points();
        System.out.println("Enter point totals, -1 stops:"); 
        
        while (true) {
            int value = Integer.valueOf(scanner.nextInt());
            if (value == -1) {
                System.out.println("Point average (all): " + pointList.getAverage());
                System.out.println("Point average (passing): " + pointList.getAveragePassing());
                System.out.println("Pass percentage: " + pointList.passPercentage());
                pointList.gradeDistribution();
                break;
            }
            else {
                pointList.addToList(value);
                pointList.addToPassingList(value);
            }
        }
        
    }
}
