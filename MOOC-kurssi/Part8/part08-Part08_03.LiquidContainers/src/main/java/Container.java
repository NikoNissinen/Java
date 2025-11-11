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
    
    public void addAmount(int value) {
        if (value > 0) {
            this.amount += value;
            if (this.amount > 100) {
                this.amount = 100;
            }
        }
    }
    
    public void moveAmount(Container containerTwo, int value) {
        if (value > 0) {
            if (this.amount < value) {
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
    
    public void removeAmount(int value) {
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
