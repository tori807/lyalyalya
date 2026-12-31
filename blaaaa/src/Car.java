
// INHERITANCE: Car is-a Vehicle
public class Car extends Vehicle {
    private int doors;

    // COMPOSITION: Car owns Engine (final & created inside Car's constructor)
    private final Engine engine;

    // AGGREGATION: Car has-a Driver (created externally, survives independently)
    private Driver driver;

    public Car(String brand, int year, int doors, String engineType, int horsepower) {
        super(brand, year); // Explicit call to superclass constructor
        this.doors = doors;
        this.engine = new Engine(engineType, horsepower); // Lifecycle bound to Car
    }

    public int getDoors() {
        return doors;
    }

    public Engine getEngine() {
        return engine;
    }

    public Driver getDriver() {
        return driver;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    @Override
    public void start() {
        super.start(); // Reuse superclass behavior
        engine.ignite(); // Delegate to owned Engine (Composition)
        if (driver != null) {
            System.out.println("Driven by: " + driver.getName());
        } else {
            System.out.println("No driver currently assigned.");
        }
    }

    @Override
    public String toString() {
        return super.toString() + " | Doors: " + doors + " | Engine: " + engine;
    }
}
