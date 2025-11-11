
import java.util.Scanner;

public class NameOfTheOldest {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        int oldest = 0;
        String name = "";
        
        while (true) {
            String input = String.valueOf(scanner.nextLine());
            if (input.equals("")) {
                break;
            } else {
                String[] parts = input.split(",");
                if (Integer.valueOf(parts[1]) > oldest) {
                    oldest = Integer.valueOf(parts[1]);
                    name = parts[0];
                }
            }
        }
        System.out.println("Name of the oldest: " + name);


    }
}
