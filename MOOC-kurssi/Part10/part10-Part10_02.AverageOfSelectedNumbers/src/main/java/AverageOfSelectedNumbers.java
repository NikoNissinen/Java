
import java.util.ArrayList;
import java.util.OptionalDouble;
import java.util.Scanner;

public class AverageOfSelectedNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // toteuta ohjelmasi tänne
        ArrayList<String> list = new ArrayList<>();
        System.out.println("Input numbers, type \"end\" to stop.");
        
        while (true) {
            String command = scanner.nextLine();
            if (command.equalsIgnoreCase("end")) {
                System.out.println("Print the average of the negative numbers or the positive numbers? (n/p)");
                String endCommand = scanner.nextLine();
                if (endCommand.equalsIgnoreCase("n")) {
                    double endValueN = list.stream()
                        .mapToInt(s -> Integer.valueOf(s))
                        .filter(number -> number < 0)
                        .average()
                        .getAsDouble();
                    System.out.println("Average of the negative numbers: " + endValueN);
                }
                if (endCommand.equalsIgnoreCase("p")) {
                    double endValueP = list.stream()
                        .mapToInt(s -> Integer.valueOf(s))
                        .filter(number -> number > 0)
                        .average()
                        .getAsDouble();
                    System.out.println("Average of the negative numbers: " + endValueP);
                }
                break;
            }
            list.add(command);
        }

    }
}
