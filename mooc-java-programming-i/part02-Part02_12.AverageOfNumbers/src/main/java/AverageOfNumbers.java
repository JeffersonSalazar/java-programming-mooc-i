
import java.util.Scanner;

public class AverageOfNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int numOfNumbers = 0;
        int sumOfNumbers = 0;
        double average = 0;
        
        while(true) {
            System.out.println("Give a number: ");
            int number = Integer.valueOf(scanner.nextLine());
            
            if (number == 0){
                break;
            }
            
            if (number < 0 || number > 0){
                numOfNumbers = numOfNumbers + 1; 
            }
            
            if (number < 0 || number > 0) {
                sumOfNumbers = sumOfNumbers + number;
            }
            
            if (number < 0 || number > 0) {
                average = (double)sumOfNumbers / numOfNumbers;
            }
        }
        
        System.out.println("Average of the numbers: " + average);

    }
}
