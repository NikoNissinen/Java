
import java.util.Scanner;

public class NumberOfNegativeNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int numbers = 0;
        
        while (true) {
            System.out.println("Give a number:");
            int value = Integer.valueOf(scanner.nextInt());
            
            if (value == 0) {
                System.out.println("Number of negative numbers: " + numbers);
                break;
                
            } else if (value > 0) {
                continue;
                
            } else {
                numbers = numbers + 1;
                continue;       
            }
        }

    }
}
