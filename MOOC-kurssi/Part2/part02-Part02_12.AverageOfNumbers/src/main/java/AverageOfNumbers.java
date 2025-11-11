
import java.util.Scanner;

public class AverageOfNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int numbers = 0;
        double times = 0.0;
        
        while (true) {
            System.out.println("Give a number:");
            int value = Integer.valueOf(scanner.nextLine());
            
            if (value == 0) {
                System.out.println("Average of the numbers: " + (numbers/times));
                break;
                
            } else {
                numbers = numbers + value;
                times = times + 1;
            }
        }

    }
}
