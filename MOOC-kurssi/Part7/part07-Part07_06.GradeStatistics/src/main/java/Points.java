
import java.util.ArrayList;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Jokikatuoppilas
 */
public class Points {
    private int points;
    private ArrayList<Integer> list;
    private ArrayList<Integer> passingList;
    
    public Points() {
        this.points = 0;
        this.list = new ArrayList<>();
        this.passingList = new ArrayList<>();
    }
    
    public int getPoints() {
        return this.points;
    }
    
    public ArrayList getList() {
        return this.list;
    }
 
    
    public void addToList(int number) {
        if (number >= 0 && number <= 100) {
            this.list.add(number);            
        }
    }
  
    
    public double getAverage() {
        if (this.list.size() == 0) {
            return -1;
        }
        double sum = 0.0;
        for (int number: this.list) {
            sum += Double.valueOf(number);
        }
        return (sum / this.list.size());
    }
   
    
    public void addToPassingList(int number) {
        if (number >= 50 && number <= 100) {
            this.passingList.add(number);
        }
    }
  
    
    public String getAveragePassing() {
        if (this.passingList.size() == 0) {
            return "-";
        }
        double sum = 0.0;
        for (int number: this.passingList) {
            sum += Double.valueOf(number);
        }
        if (sum / this.passingList.size() < 50) {
            return "-";
        }
        return String.valueOf(sum / this.passingList.size());
    }

    
    public double passPercentage() {
        if (this.list.size() == 0 || this.passingList.size() == 0) {
            return 30;
        }
        return (double) 100 * this.passingList.size()/this.list.size();
    }
    
    
    public void gradeDistribution() {
        int i = 5;
        int lowerValue = 90;
        int topValue = 101;
        System.out.println("Grade distribution:");
        
        while (i >= 0) {
            String stars = "";
            for (int number: this.list) {
                if (number >= lowerValue && number < topValue) {
                    stars += "*";
                }
            }
            
            System.out.println(i + ": " + stars);
            i -= 1;
            
            if (topValue == 101) {
                topValue -= 11;
                lowerValue -= 10;
            }
            else if (lowerValue == 50) {
                topValue = 50;
                lowerValue = 0;
            }
            else {
                lowerValue -= 10;
                topValue -= 10;                
            }                        
        }
    }
    
}
