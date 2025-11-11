
import java.util.Scanner;

public class LiquidContainers {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Container containerOne = new Container();
        Container containerTwo = new Container();


        while (true) {
            System.out.println("First: " + containerOne.toString());
            System.out.println("Second: " + containerTwo.toString());
            
            String input = scan.nextLine();
            if (input.equals("quit")) {
                break;
            }
            String[] parts = input.split(" ");
            String command = parts[0];
            int value = Integer.valueOf(parts[1]);
            
            if (command.equalsIgnoreCase("add")) {
                containerOne.addAmount(value);
            }
            if (command.equalsIgnoreCase("move")) {
                containerOne.moveAmount(containerTwo, value);
            }
            if (command.equalsIgnoreCase("remove")) {
                containerTwo.removeAmount(value);
            }


        }
    }

}
