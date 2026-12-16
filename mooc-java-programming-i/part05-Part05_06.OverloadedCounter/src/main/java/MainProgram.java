
import java.util.Scanner;

public class MainProgram {

    public static void main(String[] args) {
        // Test your counter here
        Scanner scanner = new Scanner(System.in);

        System.out.println("Number:");
        int number = Integer.valueOf(scanner.nextLine());

        Counter value = new Counter(number);
        System.out.println(value);
        
        value.increase();
        System.out.println(value);

        value.increase(10);
        System.out.println(value);

        value.decrease();
        System.out.println(value);

        value.decrease(5);
        System.out.println(value);

        value.increase(-50);
        System.out.println(value);

        value.decrease(-30);
        System.out.println(value);

        value.increase(5);
        System.out.println(value);

        value.decrease(10);
        System.out.println(value);

    }
}
