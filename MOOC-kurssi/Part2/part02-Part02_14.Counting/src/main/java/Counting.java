
import java.util.Scanner;

public class Counting {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int value = Integer.valueOf(scanner.nextInt());
        
        for (int i = 0; i <= value; i++) {
            System.out.println(i);
        }

    }
}
