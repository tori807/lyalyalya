package qadam;

public class Booking {
    private String studentName;
    private String tutorName;
    private int duration;
    private boolean isConfirmed;

    public Booking() {
        this.studentName = "Unknown";
        this.tutorName = "Unknown";
        this.duration = 60;
        this.isConfirmed = false;
    }

    public Booking(String studentName, String tutorName,
                   int duration, boolean isConfirmed) {
        this.studentName = studentName;
        this.tutorName = tutorName;
        this.duration = duration;
        this.isConfirmed = isConfirmed;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getTutorName() {
        return tutorName;
    }

    public int getDuration() {
        return duration;
    }

    public boolean getIsConfirmed() {
        return isConfirmed;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public void setTutorName(String tutorName) {
        this.tutorName = tutorName;
    }

    public void setIsConfirmed(boolean isConfirmed) {
        this.isConfirmed = isConfirmed;
    }

    public String displayInfo() {
        return "Student: " + studentName +
                "\nTutor: " + tutorName +
                "\nDuration: " + duration + " minutes" +
                "\nConfirmed: " + isConfirmed;
    }

    public void setDuration(int duration) {
        if (duration > 0) {
            this.duration = duration;
        }
    }

    public double calculatePrice(double pricePerHour) {
        return pricePerHour * duration / 60.0;
    }

    public void confirmBooking() {
        this.isConfirmed = true;
    }
}
