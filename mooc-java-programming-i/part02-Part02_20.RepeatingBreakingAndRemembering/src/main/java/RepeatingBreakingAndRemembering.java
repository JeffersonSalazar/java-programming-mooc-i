
import java.util.Scanner;

public class RepeatingBreakingAndRemembering {

    public static void main(String[] args) {
        
        // This exercise is worth five exercise points, and it is 
        // gradually extended part by part.
        
        // If you want, you can send this exercise to the server
        // when it's just partially done. In that case the server will complain about 
        // the parts you haven't done, but you'll get points for the finished parts.
        
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Give numbers:");
        
        int sumOfNumbers = 0;
        int numberOfNumbers = 0;
        double average = 0;
        int even = 0;
        int odd = 0;

        while (true){
            int number = Integer.valueOf(scanner.nextLine());
            if (number == -1){
                break;
            }
            
            if (number < -1 || number > -1){
                sumOfNumbers += number;
            }
            
            if (number < -1 || number > -1 ){
                numberOfNumbers += 1;
            }
            
            if (number < -1 || number > -1 ){
                average = (double) sumOfNumbers / numberOfNumbers;
            }
            
            if (number < -1 || number > -1 && number % 2 == 0){
                even += 1;
            }
            
            if (number < -1 || number > -1 && number % 2 == 1){
                odd += 1;
            }
        }
        
        System.out.println("Thx! Bye!");
        System.out.println("Sum: " + sumOfNumbers);
        System.out.println("Numbers: " + numberOfNumbers);
        System.out.println("Average: " + average);
        System.out.println("Even: " + even);
        System.out.println("Odd: " + odd);
        
    }
}
