
import java.util.ArrayList;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
/**
 *
 * @author Jefferson
 */
public class Points {

    private ArrayList<Integer> points;

    public Points() {
        this.points = new ArrayList<>();
    }

    public void addPoint(int point) {
        if (point <= 100 && point >= 0) {
            this.points.add(point);
        }
    }

    public double averageAll() {
        int sum = 0;
        for (int i = 0; i < this.points.size(); i++) {
            sum += this.points.get(i);
        }

        double average = (double) sum / this.points.size();
        return average;
    }

    public double averagePassing() {
        int sum = 0;
        int passing = 0;

        for (int i = 0; i < this.points.size(); i++) {
            if (this.points.get(i) >= 50) {
                sum += this.points.get(i);
                passing++;
            }
        }
        double average = (double) sum / passing;
        return average;
    }

    public double passPercentage() {
        double percentage = 0;
        int passing = 0;

        for (int i = 0; i < this.points.size(); i++) {
            if (this.points.get(i) >= 50) {
                passing++;
            }
        }
        percentage = (double) (100 * passing) / this.points.size();
        return percentage;
    }

    public String gradeDistribution() {
        String five = "5:";
        String four = "4:";
        String three = "3:";
        String two = "2:";
        String one = "1:";
        String zero = "0:";

        for (int i = 0; i < this.points.size(); i++) {
            if (this.points.get(i) < 50) {
                zero += "*";
            } else if (this.points.get(i) >= 50 && this.points.get(i) < 60) {
                one += "*";
            } else if (this.points.get(i) >= 60 && this.points.get(i) < 70) {
                two += "*";
            } else if (this.points.get(i) >= 70 && this.points.get(i) < 80) {
                three += "*";
            } else if (this.points.get(i) >= 80 && this.points.get(i) < 90) {
                four += "*";
            } else if (this.points.get(i) >= 90) {
                five += "*";
            }
        }
        return five + "\n" + four + "\n" + three + "\n" + two + "\n" + one + "\n" + zero;
    }
}
