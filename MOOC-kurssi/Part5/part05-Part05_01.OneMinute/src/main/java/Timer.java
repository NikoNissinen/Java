/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Jokikatuoppilas
 */
public class Timer {
    private int hundreds;
    private int seconds;
    
    public Timer() {
        this.hundreds = 0;
        this.seconds = 0;
    }
    
    public String toString() {
        if (this.hundreds < 10 && this.seconds < 10) {
            return "0" + this.seconds + ":0" + this.hundreds;
        } else if (this.hundreds < 10 && this.seconds >= 10) {
            return this.seconds + ":0" + this.hundreds;        
        } else if (this.hundreds >= 10 && this.seconds < 10) {
            return "0" + this.seconds + ":" + this.hundreds;
        } else {
            return String.valueOf(this.seconds) + ":" + String.valueOf(this.hundreds);
        }
    }
    
    public void advance() {
        this.hundreds = this.hundreds + 1;
        if (this.hundreds == 100) {
            this.seconds++;
            this.hundreds = 0;
            if (this.seconds == 100) {
                this.seconds = 0;
            }
        }
    }
    
    public int getHundreds() {
        return this.hundreds;

    }
    public int getSeconds() {
        return this.seconds;
    }
    
}
