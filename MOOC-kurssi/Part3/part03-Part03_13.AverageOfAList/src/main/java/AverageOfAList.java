
import java.util.ArrayList;
import java.util.Scanner;

public class AverageOfAList {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // implement here a program, that first reads user input
        // adding them on a list until user gives -1.
        // Then it computes the average of the numbers on the list
        // and prints it.
        ArrayList<Integer> list = new ArrayList<>();
        
        while (true) {
            int input = Integer.valueOf(scanner.nextInt());
            if (input == -1) {
                break;
            }
            list.add(input);
        }
        System.out.println("");
        
        double count = 0;
        int sum = 0;
        
        for (Integer number: list) {
            sum += number;
            count += 1.0;
        }
        System.out.println("Average: " + (sum / count));
    }
}
