public class CoffeeDecorator {
    Coffee coffee;
    Glass glass;

    public CoffeeDecorator(Coffee coffee, Glass glass) {
        this.coffee = coffee;
        this.glass = glass;
    }

    public Glass getGlass() {
        return glass;
    }

    @Override
    public String toString() {
        return "CoffeeDecorator{" +
                "coffee=" + coffee +
                ", glass=" + glass +
                '}';
    }
}
