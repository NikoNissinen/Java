
public class Printer {

    public static void main(String[] args) {
        // You can test the method here
        int[] array = {5, 1, 3, 4, 2};
        printArrayInStars(array);
    }

    public static void printArrayInStars(int[] array) {
        // Write some code in here
        String star = "";
        
        
        for (int i = 0; i < array.length; i++) {
            int count = 0;
            while (true) {
                if (count < array[i]) {
                    star += "*";
                    count += 1;
                } else {
                    System.out.println(star);
                    star = "";
                    count = 0;
                    break;
                }
            }
        }
    }

}
