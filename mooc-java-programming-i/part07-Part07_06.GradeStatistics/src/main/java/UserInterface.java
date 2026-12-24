
import java.util.Scanner;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
/**
 *
 * @author Jefferson
 */
public class UserInterface {

    private Scanner scanner;
    private Points points;

    public UserInterface(Scanner scanner, Points points) {
        this.scanner = scanner;
        this.points = points;
    }

    public void start() {
        readNumber();
        averageAll();
        averagePassing();
        passPercentage();
        gradeDistribution();
    }

    public void readNumber() {
        System.out.println("Enter point totals, -1 stops:");
        while (true) {
            int number = Integer.valueOf(this.scanner.nextLine());
            if (number == -1) {
                break;
            }
            this.points.addPoint(number);
        }
    }

    public void averageAll() {
        System.out.println("Point average (all): " + this.points.averageAll());
    }

    public void averagePassing() {
        System.out.println("Point average (passing): " + this.points.averagePassing());
    }

    public void passPercentage() {
        System.out.println("Pass percentage: " + this.points.passPercentage());
    }

    public void gradeDistribution() {
        System.out.println("Grade distribution: " + "\n" + this.points.gradeDistribution());
    }
}
