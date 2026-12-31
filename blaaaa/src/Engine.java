public class Engine {
    private final String type;
    private final int horsepower;

    public Engine(String type, int horsepower) {
        this.type = type;
        this.horsepower = horsepower;
    }

    public String getType() {
        return type;
    }

    public int getHorsepower() {
        return horsepower;
    }

    public void ignite() {
        System.out.println("Engine [" + type + ", " + horsepower + " HP] ignited.");
    }

    @Override
    public String toString() {
        return type + " (" + horsepower + " HP)";
    }
}
