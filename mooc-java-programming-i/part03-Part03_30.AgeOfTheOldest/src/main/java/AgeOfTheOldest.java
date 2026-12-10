
import java.util.Scanner;

public class AgeOfTheOldest {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int biggest = 0;
        while (true) {
            String input = scanner.nextLine();
            if (input.equals("")) {
                break;
            }
            String[] pieces = input.split(",");
            int age = Integer.valueOf(pieces[1]);

            if (age > biggest){
                biggest = age;
            }

        }
        System.out.println("Age of the oldest: " + biggest);

    }
}
