
import java.util.Scanner;

public class SumOfASequenceTheSequel {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("First number?");
        int start = Integer.valueOf(scanner.nextInt());
        
        System.out.println("Last number?");
        int finish = Integer.valueOf(scanner.nextInt());
        
        int sum = 0;
                
        for (int i = start; start <= finish; start++) {
            sum += start;
        }
        System.out.println("The sum is " + sum);
    }
}
