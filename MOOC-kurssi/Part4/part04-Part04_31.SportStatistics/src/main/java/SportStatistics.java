
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

public class SportStatistics {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        ArrayList<String> teamlist = new ArrayList<>();
        System.out.println("File:");
        String file = scan.nextLine();
        System.out.println("Team:");
        String teamName = scan.nextLine();
        int count = 0;
        int wins = 0;
        int loses = 0;
        
        try (Scanner scanner = new Scanner(Paths.get(file))) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] parts = line.split(",");
                
                String homeTeam = parts[0];
                String visitTeam = parts[1];
                String homeScore = parts[2];
                String visitScore = parts[3];
                
                if (teamName.equals(homeTeam) || teamName.equals(visitTeam)) {
                    count++;
                    if (teamName.equals(homeTeam)) {
                        if (Integer.valueOf(homeScore) > Integer.valueOf(visitScore)) {
                            wins++;
                        } else {
                            loses++;
                        }
                    }
                    if (teamName.equals(visitTeam)) {
                        if (Integer.valueOf(homeScore) < Integer.valueOf(visitScore)) {
                            wins++;
                        } else {
                            loses++;
                        }
                    }                    
                }
            }         
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());   
        }
        System.out.println("Games: " + count);
        System.out.println("Wins: " + wins);
        System.out.println("Losses: " + loses);

    }

}
