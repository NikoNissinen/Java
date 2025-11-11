

public class Checker {
    
    public boolean isDayOfWeek(String string) {
        if (string.toLowerCase().matches("mon|tue|wed|thu|fri|sat|sun")) {
            System.out.println("The form is correct.");
            return true;    
        }
        System.out.println("The form is incorrect.");
        return false;        
    }
    
    public boolean allVowels(String string) {
        if (string.toLowerCase().matches("^[aeiou]*")) {
            System.out.println("The form is correct.");
            return true;
        }
        System.out.println("The form is incorrect.");
        return false;
    }
    
    public boolean timeOfDay(String string) {
        if (string.matches("(?:[01]\\d|2[0123]):(?:[012345]\\d):(?:[012345]\\d)")) {   
            return true;
        }
        return false;
    }
}
