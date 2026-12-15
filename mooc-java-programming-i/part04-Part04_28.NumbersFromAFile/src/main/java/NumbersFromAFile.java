
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

public class NumbersFromAFile {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();

        System.out.println("File? ");
        String file = scanner.nextLine();
        try ( Scanner scan = new Scanner(Paths.get(file))) {

            while (scan.hasNextLine()) {
                int number = Integer.valueOf(scan.nextLine());
                
                list.add(number);
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("Lower bound? ");
        int lowerBound = Integer.valueOf(scanner.nextLine());
        System.out.println("Upper bound? ");
        int upperBound = Integer.valueOf(scanner.nextLine());
        
        int sum = 0;
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) >= lowerBound && list.get(i) <= upperBound){
                sum++;
            } 
        }
        System.out.println("Numbers: " + sum);

    }

}
