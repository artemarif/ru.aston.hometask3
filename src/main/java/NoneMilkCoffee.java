public class NoneMilkCoffee implements CreateStrategy {
    @Override
    public void createCoffee() {
        System.out.println("Ваш кофе без молока" + new Coffee.CoffeeBuilder(500, Strength.STRONG).setMilk(Milk.NONE).create());
    }
}