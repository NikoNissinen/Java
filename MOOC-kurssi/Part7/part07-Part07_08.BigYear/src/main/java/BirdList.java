
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Jokikatuoppilas
 */
public class BirdList {
    private ArrayList<Birds> list;
    private Scanner scanner;
    
    public BirdList() {
        this.list = new ArrayList<>();
        this.scanner = new Scanner(System.in);
    }
    
    public void addBird(Birds bird) {
        this.list.add(bird);
    }
    
    public void printAllBirds() {
        for (Birds bird: this.list) {
            System.out.println(bird);
        }
    }
    
    public void printOneBird(String name) {
        for (Birds bird: this.list) {
            if (name.equalsIgnoreCase(bird.getName())) {
                System.out.println(bird.toString());
                break;
            }
        }
        System.out.println("Not a bird!");
    }
    
    public void addCount(String name) {
        for (Birds bird: this.list) {
            if (bird.getName().equalsIgnoreCase(name)) {
                bird.addCount();
                break;
            }
        }
        System.out.println("Not a bird!");
    }
    
}
