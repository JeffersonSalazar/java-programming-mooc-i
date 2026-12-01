
import java.util.Scanner;

public class CheckingTheAge {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("How old are you?");
        int old = Integer.valueOf (scan.nextLine());
        
        if(120 >= old && old >= 0){
            System.out.println("Ok");
        }   else {
            System.out.println("Impossible!");
        }
    }
}
