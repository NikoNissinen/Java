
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
    private Scanner scanner;
    private TodoList todoList;
    
    public UserInterface(TodoList todoList, Scanner scanner) {
        this.scanner = scanner;
        this.todoList = todoList;
    }
    
    public void start() {
        while (true) {
            System.out.println("Command: ");
            String command = this.scanner.nextLine();
            
            if (command.equals("stop")) {
                break;
            }
            else if (command.equals("add")) {
                System.out.println("To add: ");
                String task = this.scanner.nextLine();
                this.todoList.add(task);
            }
            else if (command.equals("list")) {
                this.todoList.print();
            }
            else if (command.equals("remove")) {
                System.out.println("Which one is removed? ");
                int removal = this.scanner.nextInt();
                this.todoList.remove(removal);
            }
        }
    }
}
