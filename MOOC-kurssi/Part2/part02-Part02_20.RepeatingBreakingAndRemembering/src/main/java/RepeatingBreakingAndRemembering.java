
import java.util.Scanner;

public class RepeatingBreakingAndRemembering {

    public static void main(String[] args) {
        
        // This exercise is worth five exercise points, and it is 
        // gradually extended part by part.
        
        // If you want, you can send this exercise to the server
        // when it's just partially done. In that case the server will complain about 
        // the parts you haven't done, but you'll get points for the finished parts.
        
        Scanner scanner = new Scanner(System.in);
        
        int sum = 0;
        int numbers = 0;
        double mean = 0.0;
        int even = 0;
        int odd = 0;
        
        while (true) {
            System.out.println("Give numbers:");
            int value = Integer.valueOf(scanner.nextInt());
            
            if (value == -1) {
                System.out.println("Thx! Bye!");
                break;
            }
            sum += value;
            numbers += 1;
            mean += 1.0;
            if (value % 2 == 0) {
                even += 1;
            } else {
                odd += 1;
            }
            
        }
        System.out.println("Sum: " + sum);
        System.out.println("Numbers: " + numbers);
        System.out.println("Average: " + (sum / mean));
        System.out.println("Even: " + even);
        System.out.println("Odd: " +  odd);
    }
}
