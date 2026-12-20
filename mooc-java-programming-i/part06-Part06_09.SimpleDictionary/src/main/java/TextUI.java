
import java.util.Scanner;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
/**
 *
 * @author Jefferson
 */
public class TextUI {

    private Scanner scanner;
    private SimpleDictionary dictionary;

    public TextUI(Scanner scanner, SimpleDictionary dictionary) {
        this.scanner = scanner;
        this.dictionary = dictionary;
    }

    public void start() {
        while (true) {
            System.out.println("Command:");
            String command = scanner.nextLine();
            if (command.equals("end")) {
                end();
                break;
            } else if (command.equals("add")) {
                add();
                continue;
            } else if (command.equals("search")) {
                search();
                continue;
            } else {
                System.out.println("Unkown command");
            }
        }
    }

    public void end() {
        System.out.println("Bye bye!");
    }

    public void add() {
        System.out.println("Word:");
        String word = scanner.nextLine();
        System.out.println("Translation:");
        String Translation = scanner.nextLine();

        this.dictionary.add(word, Translation);
    }

    public void search() {
        System.out.println("To be translated:");

        String word = scanner.nextLine();
        String translation = this.dictionary.translate(word);

        if (translation == null) {
            System.out.println("Word " + word + " was not found");
        } else {
            System.out.println(this.dictionary.translate(word));
        }

    }

}
