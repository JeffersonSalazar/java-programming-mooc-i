
import java.util.Scanner;

public class AverageOfPositiveNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int numOfNumbers = 0;
        int sumOfNumbers = 0;
        double average = 0;

        while (true) {
            int number = Integer.valueOf(scanner.nextLine());
            
            if (number == 0){
                break;
            }
            
            if (number > 0){
                numOfNumbers = numOfNumbers + 1;
            }
            
            if (number > 0) {
                sumOfNumbers = sumOfNumbers + number;
            }
            
            if (number > 0) {
                average = (double) sumOfNumbers / numOfNumbers;
            }
        }
        
        if (average > 0){
            System.out.println(average);
        }   else {
            System.out.println("Cannot calculate the average");
        } 
    }
}
