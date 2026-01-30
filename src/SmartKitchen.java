public class SmartKitchen {
    private CoffeeMaker brewMaster;
    private Refrigerator iceBox;
    private DishWasher dishwasher;

    public SmartKitchen() {
        brewMaster = new CoffeeMaker();
        iceBox = new Refrigerator();
        dishwasher = new DishWasher();
    }

    public CoffeeMaker getBrewMaster() {
        return brewMaster;
    }

    public Refrigerator getIceBox() {
        return iceBox;
    }

    public DishWasher getDishwasher() {
        return dishwasher;
    }

    public void setSmartKitchenState(boolean needsCoffee, boolean needsFood, boolean needsDishesWashed) {
        brewMaster.setHasWorkToDo(needsCoffee);
        iceBox.setHasWorkToDo(needsFood);
        dishwasher.setHasWorkToDo(needsDishesWashed);
    }

    public void doKitchenWork() {
        brewMaster.brewCoffee();
        iceBox.orderFood();
        dishwasher.doDishes();
    }
}
