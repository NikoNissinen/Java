
import java.util.Scanner;

public class NumberAndSumOfNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int sum = 0;
        int times = 0;
        
        while (true) {
            System.out.println("Give a number:");
            int value = Integer.valueOf(scanner.nextInt());
            
            if (value == 0) {
                System.out.println("Number of numbers: " + times);
                System.out.println("Sum of the numbers: " + sum);
                break;
                
            } else {
                sum = sum + value;
                times = times + 1;
                continue;
            }
        }

    }
}
