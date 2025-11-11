
public class Program {

    public static void main(String[] args) {
        // Test your method here
        int[][] matrix = {
            {3, 2, 7, 6},
            {2, 4, 1, 0},
            {3, 2, 1, 0}
        };

        System.out.println(arrayAsString(matrix));        
    }
    
    public static String arrayAsString(int[][] array) {
        String toReturn = "";
        for (int row = 0; row < array.length; row++) {
            for (int column = 0; column < array[row].length; column++) {
                toReturn += String.valueOf(array[row][column]);
                if (column + 1 == array[row].length) {
                    toReturn += "\n";
                }
            }            
        } 
        return toReturn;
    }

}
