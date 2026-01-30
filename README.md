# Java-Smart-Kitchen

Java-Smart-Kitchen is a small demonstration project that models IoT kitchen appliances using object-oriented principles in Java. The project shows how devices like a `Refrigerator`, `CoffeeMaker`, and `DishWasher` can be composed and coordinated in a `SmartKitchen` application. The code is intentionally simple and focused on clear architecture and modular design.

**Features**

- Simple, readable Java code modeling kitchen devices.
- Demonstrates composition and interaction between objects.
- Easy to compile and run from source.

**Repository Structure**

- `src/` - Java source files:
  - `Main.java` - application entry point that starts the simulation.
  - `SmartKitchen.java` - orchestrates appliances and simulates interactions.
  - `Refrigerator.java` - refrigerator behavior and state.
  - `CoffeeMaker.java` - coffee maker behavior and state.
  - `DishWasher.java` - dishwasher behavior and state.

**Prerequisites**

- Java 17 or newer (JDK installed and `java`/`javac` on PATH).

**Build & Run**
From the project root, you can compile and run the project with these commands:

```bash
javac -d bin src/*.java
java -cp bin Main
```

Or as a single line:

```bash
javac -d bin src/*.java && java -cp bin Main
```

**What to expect**

- Running `Main` prints simulated appliance actions to the console and demonstrates how the `SmartKitchen` coordinates devices.

**Extending the project**

- Add new appliance classes implementing clear public methods for actions (e.g., `start()`, `stop()`, `status()`).
- Replace console output with an event system or GUI for richer simulations.

**License & Author**

- See the `LICENSE` file in this repository for license details.
- Author: ChandanaPrabhakar
