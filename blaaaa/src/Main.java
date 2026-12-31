public class Main {
    public static void main(String[] args) {
        System.out.println("=== 1. INHERITANCE (is-a) ===");
        Car sedan = new Car("Toyota Camry", 2024, 4, "2.5L Inline-4", 203);
        // Inherited getters from Vehicle + Car's own field
        System.out.println("Inherited brand: " + sedan.getBrand());
        System.out.println("Inherited year:  " + sedan.getYear());
        System.out.println("Car doors:       " + sedan.getDoors());

        System.out.println("\n=== 2. COMPOSITION (part-of / owns) ===");
        // Engine was created inside Car and cannot exist or be swapped independently
        System.out.println("Car details: " + sedan);
        sedan.start();

        System.out.println("\n=== 3. AGGREGATION (has-a / uses) ===");
        // Driver exists independently of any Car
        Driver driver = new Driver("Ayan", "KZ-482910");
        System.out.println("Independent driver created: " + driver);

        // Assign driver to sedan
        sedan.setDriver(driver);
        sedan.start();

        // Driver can leave sedan and be reassigned to another Car (independent lifecycle)
        sedan.setDriver(null);
        Car suv = new Car("Hyundai Tucson", 2025, 5, "1.6L Turbo", 180);
        suv.setDriver(driver);

        System.out.println("\nAfter reassigning driver to another car:");
        suv.start();
    }
}
