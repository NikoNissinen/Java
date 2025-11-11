
import java.util.Scanner;

public class mainProgram {

    public static void main(String[] args) {
        // NB! Do not create other scanner objects than the one below
        // if and when you create other classes, pass the scanner to them
        // as a parameter

        Scanner scan = new Scanner(System.in);
        BirdList list = new BirdList();
        
        while (true) {
            System.out.println("?");
            String command = scan.nextLine();
            
            if (command.equalsIgnoreCase("quit")) {
                break;
            }
            else if (command.equalsIgnoreCase("add")) {
                System.out.println("Name: ");
                String name = scan.nextLine();
                System.out.println("Name in Latin: ");
                String nameLatin = scan.nextLine();
                list.addBird(new Birds(name, nameLatin));
            }
            else if (command.equalsIgnoreCase("Observation")) {
                System.out.println("Bird?");
                String bird = scan.nextLine();
                list.addCount(bird);
            }
            else if (command.equalsIgnoreCase("One")) {
                System.out.println("Bird?");
                String name = scan.nextLine();
                list.printOneBird(name);
            }
            else if (command.equalsIgnoreCase("All")) {
                list.printAllBirds();
            }
        }

    }

}
