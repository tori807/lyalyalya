public class Vehicle {
    private String brand;
    private int year;

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    public String getBrand() {
        return brand;
    }

    public int getYear() {
        return year;
    }

    public void start() {
        System.out.println(brand + " (" + year + ") is preparing to start...");
    }

    @Override
    public String toString() {
        return brand + " (" + year + ")";
    }
}
