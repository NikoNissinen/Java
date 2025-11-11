
import java.util.ArrayList;
import java.util.Scanner;

public class AverageOfPositiveNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();
        int sum = 0;
        
        while (true) {
            int value = scanner.nextInt();
            
            if (value == 0) {
                if (list.size() == 0) {
                    System.out.println("Cannot calculate the average");
                    break;
                } else {
                    for (int number: list) {
                        sum += number;
                    }
                    System.out.println(1.0*sum/list.size());
                    break;
                }
            }
            if (value > 0) {
                list.add(value);
            }
        }

    }
}
