public class Main {
    public static void main(String[] args) {
        System.out.println("=== 1. INHERITANCE (is-a) ===");
        Car sedan = new Car("Toyota Camry", 2024, 4, "2.5L Inline-4", 203);
        System.out.println("Inherited brand: " + sedan.getBrand());
        System.out.println("Inherited year:  " + sedan.getYear());
        System.out.println("Car doors:       " + sedan.getDoors());

        System.out.println("\n=== 2. COMPOSITION (part-of / owns) ===");
        System.out.println("Car details: " + sedan);
        sedan.start();

        System.out.println("\n=== 3. AGGREGATION (has-a / uses) ===");
        Driver driver = new Driver("Ayan", "KZ-482910");
        System.out.println("Independent driver created: " + driver);

        sedan.setDriver(driver);
        sedan.start();

        sedan.setDriver(null);
        Car suv = new Car("Hyundai Tucson", 2025, 5, "1.6L Turbo", 180);
        suv.setDriver(driver);

        System.out.println("\nAfter reassigning driver to another car:");
        suv.start();
    }
}
