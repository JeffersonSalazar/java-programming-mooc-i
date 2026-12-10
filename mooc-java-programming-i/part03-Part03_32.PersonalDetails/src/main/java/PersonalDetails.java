
import java.util.ArrayList;
import java.util.Scanner;

public class PersonalDetails {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String name = "";
        int length = 0;
        int sum = 0;
        int count = 0;

        while (true) {
            String input = scanner.nextLine();
            if (input.equals("")) {
                break;

            }

            String[] pieces = input.split(",");
            sum = sum + Integer.valueOf(pieces[1]);
            count++;
            

            if (pieces[0].length() > length) {
                length = pieces[0].length();
                name = pieces[0];
            }

        }
        double average = (double )sum / count;
        System.out.println("Longest name: " + name);
        System.out.println("Average of the birth years: " + average);

    }
}
