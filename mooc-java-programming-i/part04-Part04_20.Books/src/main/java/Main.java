
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Book> list = new ArrayList<>();
        // implement here the program that allows the user to enter 
        // book information and to examine them

        while (true) {
            System.out.println("Title:");
            String title = scanner.nextLine();
            if (title.isEmpty()) {
                break;
            }

            System.out.println("Pages:");
            int pages = Integer.valueOf(scanner.nextLine());

            System.out.println("Publication year:");
            int year = Integer.valueOf(scanner.nextLine());

            Book newBook = new Book(title, pages, year);
            list.add(newBook);
        }

        System.out.println("What information will be printed?");
        String printInformation = scanner.nextLine();

        for (int i = 0; i < list.size(); i++) {
            if (printInformation.equals("everything")) {
                System.out.println(list.get(i).everything());
            } else if (printInformation.equals("name")) {
                System.out.println(list.get(i).title());
            }
        }

    }
}
