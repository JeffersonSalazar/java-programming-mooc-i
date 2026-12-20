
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
public class Hold {

    private int maximumWeight;
    private ArrayList<Suitcase> hold;

    public Hold(int maximumWeight) {
        this.maximumWeight = maximumWeight;
        this.hold = new ArrayList();

    }

    public void addSuitcase(Suitcase suitcase) {

        if (totalWeight() + suitcase.totalWeight() <= this.maximumWeight) {
            this.hold.add(suitcase);

        }
    }

    public int totalWeight() {
        int totalWeight = 0;
        for (Suitcase hold : this.hold) {
            totalWeight += hold.totalWeight();
        }
        return totalWeight;
    }

    @Override
    public String toString() {
        if (this.hold.isEmpty()) {
            return "no suitcases" + "(0kg)";
        } else if (this.hold.size() == 1) {
            return "1 suitcase" + "("
                    + this.totalWeight() + "kg)";

        }

        return this.hold.size() + " suitcases" + "("
                + this.totalWeight() + "kg)";
    }

    public void printItems() {
        for (Suitcase suitcases : this.hold) {
            suitcases.printItems();
        }
    }

}
