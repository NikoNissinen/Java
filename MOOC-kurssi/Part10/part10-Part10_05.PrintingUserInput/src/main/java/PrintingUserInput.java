
import java.util.ArrayList;
import java.util.Scanner;

public class PrintingUserInput {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> list = new ArrayList<>();
        
        while (true) {
            String line = scanner.nextLine();
            if (line.equalsIgnoreCase("")) {
                for (String text: list)  {
                    System.out.println(text);                    
                }
                break;
                        
            }
            list.add(line);
        }

    }
}
