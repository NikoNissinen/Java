
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class PositiveNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // test your method here
        List<Integer> list = new ArrayList<>();
        list.add(2);
        list.add(-5);
        list.add(1);
        list.add(-3);
        list.add(5);

        List<Integer> newList = positive(list);

        for(Integer element : newList) {
            System.out.println(element);
            
        }        

    }
    
    public static List<Integer> positive(List<Integer> numbers) {
        List<Integer> toReturn = numbers.stream()
                .filter(n -> n > 0)
                .collect(Collectors.toCollection(ArrayList::new));
        return toReturn;
    }

}
