public class Coffee {
    private int volume;
    private Strength strength;
    private boolean sugar;
    private boolean foam;
    private Milk milk;

    private Coffee(CoffeeBuilder coffeeBuilder) {
        this.volume = coffeeBuilder.volume;
        this.strength = coffeeBuilder.strength;
        this.sugar = coffeeBuilder.sugar;
        this.foam = coffeeBuilder.foam;
        this.milk = coffeeBuilder.milk;
    }
    @Override
    public String toString() {
        return "Coffee{" +
                "volume=" + volume +
                ", strength=" + strength +
                ", sugar=" + sugar +
                ", foam=" + foam +
                ", milk=" + milk +
                '}';
    }

    public int getVolume() {
        return volume;
    }

    public Strength getStrength() {
        return strength;
    }

    public boolean isSugar() {
        return sugar;
    }

    public boolean isFoam() {
        return foam;
    }

    public Milk getMilk() {
        return milk;
    }

    public static class CoffeeBuilder {
        private int volume;
        private Strength strength;
        private boolean sugar = false;
        private boolean foam = false;
        private Milk milk = Milk.NONE;

        public CoffeeBuilder(int volume, Strength strength) {
            this.volume = volume;
            this.strength = strength;
        }

        public CoffeeBuilder setSugar(boolean sugar) {
            this.sugar = sugar;
            return this;
        }

        public CoffeeBuilder setFoam(boolean foam) {
            this.foam = foam;
            return this;
        }

        public CoffeeBuilder setMilk(Milk milk) {
            this.milk = milk;
            return this;
        }

        public Coffee create() {
            return new Coffee(this);
        }
    }
}
