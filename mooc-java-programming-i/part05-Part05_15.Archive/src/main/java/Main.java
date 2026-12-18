
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        ArrayList<Item> list = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Identfier? (empty will stop)");
            String identifier = scanner.nextLine();
            if (identifier.isEmpty()) {
                break;
            }

            System.out.println("Name? (empty will stop)");
            String name = scanner.nextLine();
            if (name.isEmpty()) {
                break;
            }

            Item newItem = new Item(identifier, name);
            if (!(list.contains(newItem))) {
                list.add(newItem);
            }

        }

        System.out.println("==Items==");

        for (Item printList : list) {
            System.out.println(printList);
        }

    }
}
