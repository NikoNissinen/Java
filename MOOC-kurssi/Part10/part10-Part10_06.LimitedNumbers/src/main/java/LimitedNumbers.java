
import java.util.ArrayList;
import java.util.Scanner;

public class LimitedNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();
        
        while (true) {
            int number = scanner.nextInt();
            if (number < 0) {
                list.stream()
                        .filter(n -> n >= 1 && n <= 5)
                        .forEach(n -> System.out.println(n));
                break;
            }
            list.add(number);
        }

    }
}
