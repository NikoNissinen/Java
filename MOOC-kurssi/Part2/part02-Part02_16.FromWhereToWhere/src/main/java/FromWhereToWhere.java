
import java.util.Scanner;

public class FromWhereToWhere {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Write your program here
        
        System.out.println("Where to?");
        int finish = Integer.valueOf(scanner.nextInt());
        
        System.out.println("Where from?");
        int start = Integer.valueOf(scanner.nextInt());
        
        for (int i = start; start <= finish; start++) {
            System.out.println(start);
        }
    }
}
