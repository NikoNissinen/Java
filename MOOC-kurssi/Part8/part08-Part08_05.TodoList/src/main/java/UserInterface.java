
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
public class UserInterface {
    private TodoList todolist;
    private Scanner scanner;
    
    public UserInterface(TodoList list, Scanner scanner) {
        this.todolist = list;
        this.scanner = scanner;
    }
    
    public void start() {
        while (true) {
            System.out.println("Command: ");
            String command = this.scanner.nextLine();
            
            if (command.equalsIgnoreCase("stop")) {
                break;
            }            
            if (command.equalsIgnoreCase("add")) {
                System.out.println("To add: ");
                String task = this.scanner.nextLine();
                this.todolist.add(task);
            }
            if (command.equalsIgnoreCase("list")) {
                this.todolist.print();
            }
            if (command.equalsIgnoreCase("remove")) {
                System.out.println("Which one is removed? ");
                int index = this.scanner.nextInt();
                this.todolist.remove(index);
            }
        }
    }
    
}
