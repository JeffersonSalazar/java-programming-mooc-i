
import java.util.Scanner;

public class Program {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Experiment with your program here
        int number = Integer.valueOf(scanner.nextLine());
        Cube newCube = new Cube (number);
        
        System.out.println(newCube.volume());
        System.out.println(newCube);
    }
}
