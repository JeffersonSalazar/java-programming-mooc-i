
import java.nio.file.Paths;
import java.util.ArrayList;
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
public class UserInterface {

    private Scanner scanner;
    private RecipeBook recipebook;

    public UserInterface(Scanner scanner, RecipeBook recipeBook) {
        this.scanner = scanner;
        this.recipebook = recipeBook;
    }

    public void start() {
        newRecipe(readFile());
        System.out.println();
        printCommands();
        readCommands();
    }

    public String readFile() {
        System.out.println("File to read:");
        String file = scanner.nextLine();
        return file;
    }

    public void newRecipe(String file) {
        ArrayList<String> temporalList = new ArrayList<>();
        try ( Scanner scan = new Scanner(Paths.get(file))) {
            while (scan.hasNextLine()) {
                String line = scan.nextLine();
                if (!line.isEmpty()) {
                    temporalList.add(line);
                }

                if (line.isEmpty() || !scan.hasNextLine()) {
                    String temporalName = temporalList.get(0);
                    int temporalCookingTime = Integer.valueOf(temporalList.get(1));
                    ArrayList<String> temporalIngredients = new ArrayList<>();

                    for (int i = 2; i < temporalList.size(); i++) {
                        temporalIngredients.add(temporalList.get(i));
                    }

                    Recipe newRecipe = new Recipe(temporalName, temporalCookingTime, temporalIngredients);
                    this.recipebook.add(newRecipe);
                    temporalList.clear();
                }
            }
        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }

    public void printCommands() {
        System.out.print("Commands:\n"
                + "list - list the recipes \n"
                + "stop - stops the program \n"
                + "find name - searches recipes by name \n"
                + "find cooking time - searches recipes by cooking time \n"
                + "find ingredient - searches recipes by ingredient \n");
    }

    public void readCommands() {
        while (true) {
            System.out.println();
            System.out.println("Enter command:");
            String command = scanner.nextLine();

            if (command.equals("list")) {
                list();
            } else if (command.equals("stop")) {
                break;
            } else if (command.equals("find name")) {
                findName();
            } else if (command.equals("find cooking time")) {
                findCookingTime();
            } else if (command.equals("find ingredient")) {
                findIngredient();
            }
        }
    }

    private void list() {
        System.out.println("Recipes:");
        this.recipebook.print();
    }

    private void findName() {
        System.out.println("Searched word:");
        String searchedWord = scanner.nextLine();
        System.out.println();
        System.out.println("Recipes:");
        this.recipebook.findName(searchedWord);
    }

    private void findCookingTime() {
        System.out.println("Max cooking time:");
        int max = Integer.valueOf(scanner.nextLine());
        System.out.println();
        System.out.println("Recipes:");
        this.recipebook.findCookingTime(max);
    }

    public void findIngredient() {
        System.out.println("Ingredeint:");
        String ingredient = scanner.nextLine();
        System.out.println();
        System.out.println("Recipes:");
        this.recipebook.findIngredient(ingredient);
    }
}
