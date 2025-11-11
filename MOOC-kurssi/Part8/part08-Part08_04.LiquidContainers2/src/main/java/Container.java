/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Jokikatuoppilas
 */
public class Container {
    private int amount;
    
    public Container() {
        this.amount = 0;
    }
    
    public int contains() {
        return this.amount;
    }
    
    public void add(int value) {
        if (value > 0) {
            this.amount += value;
            if (this.amount > 100) {
                this.amount = 100;
            }
        }
    }
    
    public void move(Container containerTwo, int value) {
        if (value > 0) {
            if (value > this.amount) {
                containerTwo.amount += this.amount;
                this.amount = 0;
            } else {
                containerTwo.amount += value;
                this.amount -= value;
            }
        }
        if (containerTwo.amount > 100) {
            containerTwo.amount = 100;
        }
    }
    
    
    public void remove(int value) {
        if (value > 0) {                    
            if (value > this.amount) {
                this.amount = 0;
            } else {
                this.amount -= value;
            }
            
        }
    }
    
    public String toString() {
        return this.amount + "/100";
    }
    
}    
