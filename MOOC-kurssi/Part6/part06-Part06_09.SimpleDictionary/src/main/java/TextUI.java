
import java.util.Scanner;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Jokikatuoppilas
 */
public class TextUI {
    private Scanner scanner;
    private SimpleDictionary dict;
    
    public TextUI (Scanner scanner, SimpleDictionary simpleDictionary) {
        this.dict = simpleDictionary;
        this.scanner = scanner;
    }

    public void start() {
        while (true) {
            System.out.print("Command: ");
            String input = scanner.nextLine();

            if (input.equals("end")) {
                break;
            }
            else if (input.equals("add")) {
                System.out.print("Word: ");
                String word = scanner.nextLine();
                System.out.print("Translation: ");
                String translation = scanner.nextLine();
                this.dict.add(word, translation);
                continue;
            }
            else if (input.equals("search")) {
                System.out.print("To be translated: ");
                String translate = scanner.nextLine();
                String translated = this.dict.translate(translate);

                if (translated == null) {
                    System.out.println("Word " + translate + " was not found");
                } else {
                    System.out.println(translated);
                }
            } else
                System.out.println("Unknown command");
        }
        System.out.print("Bye bye!");
    }
}
