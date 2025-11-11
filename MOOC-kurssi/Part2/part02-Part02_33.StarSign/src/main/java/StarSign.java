
public class StarSign {

    public static void main(String[] args) {

        
        //The tests are not checking the main, so you can modify it freely.
        //NB: If the tests don't seem to pass, you should try the methods here
        //in the main to make sure they print the correct shapes!
        
        printStars(3);
        System.out.println("\n---");  // printing --- between the shapes
        printSquare(4);
        System.out.println("\n---");
        printRectangle(5, 6);
        System.out.println("\n---");
        printTriangle(3);
        System.out.println("\n---");
    }

    public static void printStars(int number) {
        // first part of the exercise
        String stars = "";
        int i = 0;
        
        while (true) {
            if (i < number) {
                stars += "*";
                i++;
            } else {
                System.out.println(stars);
                return;
            }
        
            
        }
    }

    public static void printSquare(int size) {
        // second part of the exercise
        String stars = "";
        int i = 0;
        int j = 0;
        
        while (true) {
            if (i < size) {
                stars += "*";
                i++;
            } else {
                if (j < size) {
                    System.out.println(stars);
                    j++;
                } else {
                    return;
                }
            }
        }
    }

    public static void printRectangle(int width, int height) {
        // third part of the exercise
        String stars = "";
        int i = 0;
        int j = 0;
        
        while (true) {
            if (width > i) {
                stars += "*";
                i++;
            } else {
                if (height > j) {
                    System.out.println(stars);
                    j++;
                } else {
                    return;
                }
            }
        }
    }

    public static void printTriangle(int size) {
        // fourth part of the exercise
        String stars = "";
        int i = 0;
        
        while (true) {
            if (i < size) {
                stars += "*";
                System.out.println(stars);
                i++;
            } else {
                return;
            }
        }
    }
}
