public class Main {
    public static void main(String[] args) {
        Coffee coffee = new Coffee.CoffeeBuilder(500, Strength.STRONG)
                .setSugar(true)
                .setFoam(true)
                .create();
        NoneMilkCoffee noneMilkCoffee = new NoneMilkCoffee();
        noneMilkCoffee.createCoffee();
        ThirdMilkCoffee thirdMilkCoffee = new ThirdMilkCoffee();
        thirdMilkCoffee.createCoffee();
        HalfMilkCoffee halfMilkCoffee = new HalfMilkCoffee();
        halfMilkCoffee.createCoffee();
        CoffeeTemperatureAdaptor coffeeTemperatureAdaptor = new CoffeeTemperatureAdaptor(coffee);
        System.out.println(coffeeTemperatureAdaptor.getTemperature());
        CoffeeDecorator coffeeDecorator = new CoffeeDecorator(
                new Coffee.CoffeeBuilder(500, Strength.STRONG)
                        .setSugar(true)
                        .create(),
                Glass.STARBUCKS);
        System.out.println(coffeeDecorator);
    }
}