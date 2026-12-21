
package qadam;

public class Tutor {

    private String name;
    private String subject;
    private int experience;
    private double pricePerHour;
    private boolean isAvailable;

    private static int totalTutors = 0;

    public Tutor() {
        this.name = "Unknown";
        this.subject = "Unknown";
        this.experience = 0;
        this.pricePerHour = 0.0;
        this.isAvailable = true;

        totalTutors++;
    }

    public Tutor(String name, String subject,
                 int experience, double pricePerHour,
                 boolean isAvailable) {

        this.name = name;
        this.subject = subject;
        this.experience = experience;
        this.pricePerHour = pricePerHour;
        this.isAvailable = isAvailable;

        totalTutors++;
    }

    public String getName() {
        return name;
    }
    public String getSubject() {
        return subject;
    }
    public int getExperience() {
        return experience;
    }
    public double getPricePerHour() {
        return pricePerHour;
    }
    public boolean getIsAvailable() {
        return isAvailable;
    }

    public void setName(String name) {
        this.name = name;
    }
    public void setSubject(String subject) {
        this.subject = subject;
    }
    public void setExperience(int experience) {
        if (experience >= 0) {
            this.experience = experience;
        }
    }

    public void setPricePerHour(double pricePerHour) {
        if (pricePerHour > 0) {
            this.pricePerHour = pricePerHour;
        }
    }

    public void setIsAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }

    public String displayInfo() {
        return "Tutor: " + name +
                "\nSubject: " + subject +
                "\nExperience: " + experience +
                "\nPrice: " + pricePerHour +
                "\nAvailable: " + isAvailable;
    }

    public void changeAvailability() {
        this.isAvailable = !this.isAvailable;
    }

    public static int getTotalTutors() {
        return totalTutors;
    }
}
