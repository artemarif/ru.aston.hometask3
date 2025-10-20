package CoffeeMachine;

public class CoffeeTypeValidator implements CoffeeValidator {
    private CoffeeValidator next;

    public void setNext(CoffeeValidator next) {
        this.next = next;
    }

    public boolean validate(String coffeeType, int sugar) {
        boolean isValid = coffeeType.equals("espresso") || coffeeType.equals("latte") || coffeeType.equals("cappuccino");
        if (!isValid) {
            return false;
        }
        return next == null ? true : next.validate(coffeeType, sugar);
    }
}