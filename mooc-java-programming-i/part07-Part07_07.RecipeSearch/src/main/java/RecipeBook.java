
import java.util.ArrayList;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
/**
 *
 * @author Jefferson
 */
public class RecipeBook {

    private ArrayList<Recipe> recipeBook;

    public RecipeBook() {
        this.recipeBook = new ArrayList<>();
    }

    public void add(Recipe recipe) {
        this.recipeBook.add(recipe);
    }

    public void print() {
        for (int i = 0; i < this.recipeBook.size(); i++) {
            System.out.println(recipeBook.get(i).toString());
        }
    }

    public void findName(String word) {
        for (int i = 0; i < this.recipeBook.size(); i++) {
            if (this.recipeBook.get(i).getName().contains(word)) {
                System.out.println(recipeBook.get(i));
            }
        }
    }

    public void findCookingTime(int time) {
        for (int i = 0; i < this.recipeBook.size(); i++) {
            if (this.recipeBook.get(i).getCookingTime() <= time) {
                System.out.println(recipeBook.get(i));
            }
        }
    }

    public void findIngredient(String ingredient) {
        for (int i = 0; i < this.recipeBook.size(); i++) {
            if (this.recipeBook.get(i).getingredients().contains(ingredient)) {
                System.out.println(recipeBook.get(i));
            }
        }
    }
}
