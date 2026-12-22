
import java.util.Scanner;

public class LiquidContainers {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int first = 0;
        int second = 0;

        while (true) {

            System.out.println("First: " + first + "/100");
            System.out.println("Second: " + second + "/100");

            String input = scan.nextLine();
            System.out.println();

            if (input.equals("quit")) {
                break;
            } else {
                String[] parts = input.split(" ");
                String command = parts[0];
                int amount = Integer.valueOf(parts[1]);

                if (command.equals("add")) {
                    if (amount < 0) {
                        first = first;
                    } else if (first + amount < 100) {
                        first += amount;
                    } else {
                        first = 100;
                    }

                } else if (command.equals("move")) {
                    if (first == 0) {
                        second = 0;
                    } else if (second + amount < 0) {
                        first = first;
                        second = second;
                    } else if (amount > first) {
                        second = first;
                        first = 0;
                    } else if (second + amount < 100) {
                        first -= amount;
                        second += amount;
                    } else {
                        first = 0;
                        second = 100;
                    }

                } else if (command.equals("remove")) {
                    if (second == 0 || amount > second) {
                        second = 0;
                    } else {
                        second -= amount;
                    }

                }

            }

        }
    }

}
