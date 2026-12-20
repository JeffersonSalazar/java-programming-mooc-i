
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
public class Suitcase {

    private int maximumWeight;
    private ArrayList<Item> suitcase;

    public Suitcase(int maximumWeight) {
        this.maximumWeight = maximumWeight;
        this.suitcase = new ArrayList<>();

    }

    public void addItem(Item item) {

        if (totalWeight() + item.getWeight() <= this.maximumWeight) {
            this.suitcase.add(item);

        }
    }

    public String toString() {
        if (this.suitcase.size() == 1) {
            return "1 item" + "(" + this.suitcase.get(0).getWeight() + "kg)";
        } else if (this.suitcase.isEmpty()) {
            return "no items" + "(0kg)";
        }

        int weight = 0;
        for (Item item : this.suitcase) {
            weight += item.getWeight();
        }

        return this.suitcase.size() + " items" + "(" + weight + "kg)";
    }

    public void printItems() {
        for (Item item : this.suitcase) {
            System.out.println(item);
        }
    }

    public int totalWeight() {

        int totalWeight = 0;
        for (Item item : this.suitcase) {
            totalWeight += item.getWeight();
        }
        return totalWeight;
    }

    public Item heaviestItem() {

        if (this.suitcase.isEmpty()) {
            return null;
        }

        Item heaviestItem = this.suitcase.get(0);

        for (Item item : this.suitcase) {
            if (item.getWeight() > heaviestItem.getWeight()) {
                heaviestItem = item;
            }
        }

        return heaviestItem;
    }

}
