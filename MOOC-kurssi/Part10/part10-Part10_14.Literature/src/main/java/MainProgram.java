
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class MainProgram {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Book> bookList = new ArrayList<>();
        
        while (true) {
            System.out.println("Input the name of the book, empty stops: ");
            String command = scanner.nextLine();
            
            if (command.equalsIgnoreCase("")) {
                System.out.println(bookList.size() + " books in total.\n");
                System.out.println("Books:");
                Comparator<Book> comparator = Comparator
                        .comparing(Book::getAge)
                        .thenComparing(Book::getName);
                Collections.sort(bookList, comparator);
                for (Book b: bookList) {
                    System.out.println(b);
                }        
                break;
            }                                      
            System.out.println("Input the age recommendation: ");
            String age = scanner.nextLine();
            bookList.add(new Book(command, Integer.valueOf(age)));
            
        }

    }

}
