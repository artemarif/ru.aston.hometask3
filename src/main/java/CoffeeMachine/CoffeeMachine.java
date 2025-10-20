package CoffeeMachine;

class CoffeeMachine {
    private String model;
    private CoffeeValidator validator;

    public CoffeeMachine(String model) {
        this.model = model;
        setupValidators();
    }

    private void setupValidators() {
        CoffeeTypeValidator typeValidator = new CoffeeTypeValidator();
        SugarValidator sugarValidator = new SugarValidator();
        ResourcesValidator resourcesValidator = new ResourcesValidator();

        typeValidator.setNext(sugarValidator);
        sugarValidator.setNext(resourcesValidator);
        this.validator = typeValidator;
    }

    private boolean validateOrder(String coffeeType, int sugar) {
        return validator.validate(coffeeType, sugar);
    }

    public void makeCoffee(String coffeeType, int sugar) {
        if (validateOrder(coffeeType, sugar)) {
            System.out.println("Ваш кофе готов!");
        } else {
            System.out.println("Не могу приготовить кофе!");
        }
    }

    public String getModel() {
        return model;
    }
}