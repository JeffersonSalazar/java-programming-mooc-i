

public class FromParameterToOne {

    public static void main(String[] args) {
        printFromNumberToOne(5);
        printFromNumberToOne(2);

    }
    
    public static void printFromNumberToOne (int number){
        for (int i = 1; i <= number; number--){
            System.out.println(number);
        }
    }
}
