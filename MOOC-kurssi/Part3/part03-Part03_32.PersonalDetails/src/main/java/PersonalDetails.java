
import java.util.ArrayList;
import java.util.Scanner;

public class PersonalDetails {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        String name = "a";
        int length = name.length();
        double count = 0.0;
        int sum = 0;
        
        while (true) {
            String input = String.valueOf(scanner.nextLine());
            if (input.equals("")) {
                break;
            } else {
                String[] parts = input.split(",");
                if (length < parts[0].length()) {
                    name = String.valueOf(parts[0]);
                    length = parts[0].length();
                }
                sum += Integer.valueOf(parts[1]);
                count += 1;
            }
        }
        System.out.println("Longest name: " + name);
        System.out.println("Average of the birth years: " + (sum / count));

    }
}
