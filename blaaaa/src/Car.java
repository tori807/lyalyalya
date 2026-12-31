
public class Car extends Vehicle {
    private int doors;

    private final Engine engine;

    private Driver driver;

    public Car(String brand, int year, int doors, String engineType, int horsepower) {
        super(brand, year); 
        this.doors = doors;
        this.engine = new Engine(engineType, horsepower); 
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
        super.start(); 
        engine.ignite(); 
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
