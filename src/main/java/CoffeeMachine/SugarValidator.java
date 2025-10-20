package CoffeeMachine;

public class SugarValidator implements CoffeeValidator {
    private CoffeeValidator next;

    public void setNext(CoffeeValidator next) {
        this.next = next;
    }

    public boolean validate(String coffeeType, int sugar) {
        boolean isValid = sugar >= 0 && sugar <= 5;
        if (!isValid) {
            return false;
        }
        return next == null ? true : next.validate(coffeeType, sugar);
    }
}
