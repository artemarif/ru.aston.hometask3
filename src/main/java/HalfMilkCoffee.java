public class HalfMilkCoffee implements CreateStrategy{
    @Override
    public void createCoffee() {
        System.out.println("Ваш кофе на половину молока" + new Coffee.CoffeeBuilder(500, Strength.STRONG).setMilk(Milk.HALF).create());
    }
}
