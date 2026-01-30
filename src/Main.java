/**
 * Main entry point for the Smart Kitchen demo application.
 *
 * This class builds a `SmartKitchen` and demonstrates two ways of interacting
 * with its appliances:
 * 1) Direct appliance calls via getters (e.g. `getBrewMaster().brewCoffee()`),
 * 2) High-level coordination via `setSmartKitchenState(...)` and
 * `doKitchenWork()` which map to each appliance's work flag and action.
 *
 * The `setSmartKitchenState(boolean needsCoffee, boolean needsFood,
 * boolean needsDishesWashed)` method sets the internal `hasWorkToDo` flag on
 * `CoffeeMaker`, `Refrigerator`, and `DishWasher` respectively. When
 * `doKitchenWork()` runs, it calls each appliance action in turn:
 * - `brewCoffee()` on the `CoffeeMaker`
 * - `orderFood()` on the `Refrigerator`
 * - `doDishes()` on the `DishWasher`
 *
 * Expected console output for this demo (in order):
 * 1) Brewing coffee... (from the direct brewCoffee() call)
 * 2) Ordering food... (from the direct orderFood() call)
 * 3) Dish washing... (from the direct doDishes() call)
 * 4) Brewing coffee... (from doKitchenWork() after resetting flags)
 * 5) Dish washing... (from doKitchenWork())
 */
public class Main {
    public static void main(String[] args) {
        // Construct the kitchen and its composed appliance objects
        SmartKitchen myKitchen = new SmartKitchen();

        // Mark each appliance as having pending work (internal flag)
        myKitchen.getBrewMaster().setHasWorkToDo(true);
        myKitchen.getIceBox().setHasWorkToDo(true);
        myKitchen.getDishwasher().setHasWorkToDo(true);

        // Directly invoke appliance actions for demonstration purposes.
        // Each action prints a message only if its `hasWorkToDo` flag is true,
        // and then clears that flag.
        myKitchen.getBrewMaster().brewCoffee();
        myKitchen.getIceBox().orderFood();
        myKitchen.getDishwasher().doDishes();

        // Now set the kitchen-level state. Parameters are (needsCoffee, needsFood,
        // needsDishesWashed) and map to the appliances' work flags.
        myKitchen.setSmartKitchenState(true, false, true);

        // Let the SmartKitchen coordinate the appliances based on the flags.
        myKitchen.doKitchenWork();
    }
}