public class CoffeeTemperatureAdaptor implements Temperature {
    private Coffee coffee;
    public CoffeeTemperatureAdaptor(Coffee coffee) {
        this.coffee = coffee;
    }
    @Override
    public TemperatureEnum getTemperature() {
        if (coffee.getMilk() == Milk.THIRD) {
            return TemperatureEnum.NORMAL;
        } if (coffee.getMilk() == Milk.HALF) {
            return TemperatureEnum.COLD;
        }
        return TemperatureEnum.HOT;
    }

}
