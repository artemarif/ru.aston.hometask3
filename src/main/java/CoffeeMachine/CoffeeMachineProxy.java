package CoffeeMachine;

class CoffeeMachineProxy {
    private String location;
    private CoffeeMachine realMachine;

    public CoffeeMachineProxy(String location) {
        this.location = location;
    }

    public void makeCoffee(String coffeeType, int sugar) {
        if (realMachine == null) {
            realMachine = new CoffeeMachine("SuperCoffee 3000");
        }
        realMachine.makeCoffee(coffeeType, sugar);
    }

    public void status() {
        if (realMachine == null) {
            System.out.println("Статус: кофемашина в " + location + " не активирована");
        } else {
            System.out.println("Статус: кофемашина " + realMachine.getModel() + " работает");
        }
    }
}