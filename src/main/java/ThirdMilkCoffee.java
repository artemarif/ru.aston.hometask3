public class ThirdMilkCoffee implements CreateStrategy {
    @Override
    public void createCoffee() {
        System.out.println("Ваш кофе на треть молока" + new Coffee.CoffeeBuilder(500, Strength.STRONG).setMilk(Milk.THIRD).create());
    }
}