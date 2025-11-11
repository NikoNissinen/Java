import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        
        // implement here the program that allows the user to enter 
        // book information and to examine them
        ArrayList<Book> booklist = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        
        while (true) {
            System.out.println("Title: ");
            String name = scanner.nextLine();
            
            if (name.isEmpty()) {
                break;
            }
            System.out.println("Pages: ");
            int pages = Integer.valueOf(scanner.nextLine());
            System.out.println("Publication year: ");
            int year = Integer.valueOf(scanner.nextLine());
            
            booklist.add(new Book(name, pages, year));
        }
        
        System.out.println("What information will be printed? ");
        String input = scanner.nextLine();
        
        if (input.equals("everything") || (input.equals("name"))) {
            if (input.equals("everything")) {
                for (Book item: booklist) {
                    System.out.println(item); 
                }
            } else {
                for (Book item: booklist) {
                    System.out.println(item.getName());
                    }
        }
        }  
    }
}
