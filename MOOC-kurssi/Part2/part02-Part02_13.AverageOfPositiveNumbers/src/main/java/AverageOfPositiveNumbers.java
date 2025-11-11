
import java.util.Scanner;

public class AverageOfPositiveNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int numbers = 0;
        double times = 0.0;
        
        while (true) {
            int value = Integer.valueOf(scanner.nextLine());
            if (value == 0) {
                if (times == 0) {
                    System.out.println("Cannot calculate the average");
                    break;
                }
                System.out.println(numbers/times);
                break;
                
            } else if (value < 0) {
                continue;
            } else {
                numbers = numbers + value;
                times = times + 1;
                continue;
            }
        }

    }
}
