package CoffeeMachine;

class ResourcesValidator implements CoffeeValidator {
    private CoffeeValidator next;

    public void setNext(CoffeeValidator next) {
        this.next = next;
    }

    public boolean validate(String coffeeType, int sugar) {
        System.out.println("Проверка ресурсов");
        boolean hasWater = true;
        boolean hasCoffee = true;
        boolean hasMilk = !coffeeType.equals("espresso"); // для эспрессо молоко не нужно

        if (!hasWater) {
            System.out.println("Нет воды!");
            return false;
        }
        if (!hasCoffee) {
            System.out.println("Нет кофе!");
            return false;
        }
        if (!hasMilk) {
            System.out.println("Нет молока!");
            return false;
        }
        return next == null ? true : next.validate(coffeeType, sugar);
    }
}
