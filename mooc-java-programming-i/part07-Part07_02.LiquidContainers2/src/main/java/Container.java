/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Jefferson
 */
public class Container {

    private int number;

    public Container() {
        this.number = 0;
        ;
    }

    public int contains() {
        return this.number;
    }

    public void add(int amount) {
        if (amount < 0) {
            this.number = this.number;
        } else if (this.number + amount < 100) {
            this.number += amount;
        } else {
            this.number = 100;
        }
    }

    public void remove(int amount) {
        if (this.number == 0 || amount > this.number) {
            this.number = 0;
        } else {
            this.number -= amount;
        }
    }

    public String toString() {
        return this.number + "/100";

    }

}
