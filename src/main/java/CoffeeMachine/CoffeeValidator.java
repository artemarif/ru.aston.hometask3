package CoffeeMachine;

public interface CoffeeValidator {
    void setNext(CoffeeValidator next);
    boolean validate(String coffeeType, int sugar);
}
