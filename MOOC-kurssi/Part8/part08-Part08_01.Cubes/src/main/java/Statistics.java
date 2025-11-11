
import java.util.Scanner;

public class Cubes {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        while (true) {
            String command = scanner.nextLine();
            if (command.equalsIgnoreCase("end")) {
                break;
            }
            int number = Integer.valueOf(command);
            System.out.println(number * number * number);
        }

    }
}
