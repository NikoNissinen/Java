/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Jokikatuoppilas
 */
public class Birds {
    private String name;
    private String nameLatin;
    private int count;
    
    public Birds(String name, String nameLatin) {
        this.name = name;
        this.nameLatin = nameLatin;
        this.count = 0;
    }
    
    public String getName() {
        return this.name;
    }
    
    public String getNameLatin() {
        return this.nameLatin;
    }
    
    public int getCount() {
        return this.count;
    }
    
    public String toString() {
        return this.name + " (" + this.nameLatin + "): " + this.count + " observations";
    }
    
    public void addCount() {
        this.count++;
    }
    
}
