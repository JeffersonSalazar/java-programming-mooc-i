
public class Money {

    private final int euros;
    private final int cents;

    public Money(int euros, int cents) {

        if (cents > 99) {
            euros = euros + cents / 100;
            cents = cents % 100;
        }

        this.euros = euros;
        this.cents = cents;
    }

    public int euros() {
        return this.euros;
    }

    public int cents() {
        return this.cents;
    }

    public String toString() {
        String zero = "";
        if (this.cents < 10) {
            zero = "0";
        }

        return this.euros + "." + zero + this.cents + "e";
    }

    public Money plus(Money addition) {

        int totalEuros = this.euros + addition.euros;
        int totalCents = this.cents + addition.cents;
        Money newMoney = new Money(totalEuros, totalCents);
        return newMoney;
    }

    public boolean lessThan(Money compared) {
        if (this.euros < compared.euros) {
            return true;
        } else if (this.euros == compared.euros) {
            if (this.cents < compared.cents) {
                return true;
            }
        }

        return false;
    }

    public Money minus(Money decreaser) {
        
        int minusEuros = 0;
        int minusCents = 0;
        if (this.lessThan(decreaser) == false) {
            minusEuros = this.euros - decreaser.euros;
            minusCents = this.cents - decreaser.cents;
            if (minusCents < 0){
                minusCents += 100;
                minusEuros -=1;
            }
            
        }
        

        Money newMoney = new Money(minusEuros, minusCents);
        return newMoney;
    }

}
