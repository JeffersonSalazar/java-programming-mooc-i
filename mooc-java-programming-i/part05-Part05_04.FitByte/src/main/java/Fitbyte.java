/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Jefferson
 */
public class Fitbyte {

    private int age;
    private int restringHeartRate;
   

    public Fitbyte(int age, int restringHeartRate) {
        this.age = age;
        this.restringHeartRate = restringHeartRate;
    }

    public double maximumHeartRate() {
        double maximumHeartRate = 206.3 - (0.711 * this.age);
        return maximumHeartRate;
    }

    public double targetHeartRate(double percentageOfMaximun) {
        double targetHeartRate = ((maximumHeartRate() - this.restringHeartRate) * (percentageOfMaximun) + this.restringHeartRate);
        return targetHeartRate;
    }

}
