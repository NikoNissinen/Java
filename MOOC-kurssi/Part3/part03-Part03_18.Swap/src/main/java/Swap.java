
import java.util.Scanner;

public class Swap {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] array = new int[5];
        array[0] = 1;
        array[1] = 3;
        array[2] = 5;
        array[3] = 7;
        array[4] = 9;

        int index = 0;
        while (index < array.length) {
            System.out.println(array[index]);
            index++;
        }
        System.out.println("Give two indices to swap:");
        int value1 = Integer.valueOf(scanner.nextInt());
        int value2 = Integer.valueOf(scanner.nextInt());
        
        int helper = array[value1];
        array[value1] = array[value2];
        array[value2] = helper;
        
        

        // Implement here
        // asking for the two indices
        // and then swapping them
        System.out.println("");

        System.out.println("");
        index = 0;
        while (index < array.length) {
            System.out.println(array[index]);
            index++;
        }
    }

}
