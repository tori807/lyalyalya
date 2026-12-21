
package qadam;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Tutor tutor1 = new Tutor();

        Tutor tutor2 = new Tutor(
                "Alex",
                "Mathematics",
                5,
                4000.0,
                true
        );

        Tutor tutor3 = new Tutor(
                "Maria",
                "English",
                3,
                3500.0,
                true
        );

        System.out.println("Tutors");
        System.out.println(tutor1.displayInfo());
        System.out.println(" ");
        System.out.println(tutor2.displayInfo());
        System.out.println(" ");
        System.out.println(tutor3.displayInfo());

        Student studentDefault = new Student();

        Student student1 = new Student(
                "Victoria",
                17,
                11,
                15000.0
        );

        System.out.println("Students");
        System.out.println(studentDefault.displayInfo());
        System.out.println(" ");
        System.out.println(student1.displayInfo());

        Booking bookingDefault = new Booking();

        Booking booking1 = new Booking(
                "Victoria",
                "Alex",
                60,
                false
        );

        System.out.println("Booking");
        System.out.println(bookingDefault.displayInfo());
        System.out.println(" ");
        System.out.println(booking1.displayInfo());

        System.out.println("Create a Student");

        System.out.print("Enter student name: ");
        String name = scanner.nextLine();

        System.out.print("Enter student age: ");
        int age = scanner.nextInt();

        System.out.print("Enter student grade: ");
        int grade = scanner.nextInt();

        System.out.print("Enter student balance: ");
        double balance = scanner.nextDouble();

        Student student2 = new Student(
                name, age, grade, balance
        );

        System.out.println("Student created:");
        System.out.println(student2.displayInfo());

        System.out.println("Modify Student");

        System.out.println("Before modification:");
        System.out.println(student1.displayInfo());

        student1.setName("Victoria G.");
        student1.setBalance(20000.0);

        System.out.println("After modification:");
        System.out.println(student1.displayInfo());

        System.out.println("Student name: " + student1.getName());
        System.out.println("Student age: " + student1.getAge());
        System.out.println("Student grade: " + student1.getGrade());
        System.out.println("Student balance: " + student1.getBalance());

        System.out.println("Tutor methods");

        tutor2.setSubject("Physics");

        System.out.println("Updated subject: " + tutor2.getSubject());

        System.out.println("Before: " + tutor2.getIsAvailable());

        tutor2.changeAvailability();

        System.out.println("After: " + tutor2.getIsAvailable());

        System.out.println(tutor2.displayInfo());

        System.out.println("Student methods");

        System.out.println("Balance before: " + student1.getBalance());

        student1.addBalance(5000);

        System.out.println("Balance after: " + student1.getBalance());

        System.out.println("Booking methods");

        double price = booking1.calculatePrice(
                tutor2.getPricePerHour()
        );

        System.out.println("Lesson price: " + price + " KZT");

        booking1.setDuration(90);

        System.out.println("Updated duration: " + booking1.getDuration());

        booking1.confirmBooking();

        System.out.println("Booking confirmed: " + booking1.getIsConfirmed());

        System.out.println(booking1.displayInfo());

        booking1.setTutorName("Maria");

        System.out.println("Tutor name: " + booking1.getTutorName());
        System.out.println("Student name: " + booking1.getStudentName());

        System.out.println("All tutors");

        Tutor[] tutors = {tutor1, tutor2, tutor3};

        for (int i = 0; i < tutors.length; i++) {

            System.out.println("Tutor number: " + (i + 1));

            System.out.println(tutors[i].displayInfo());

            System.out.println(" ");
        }

        System.out.println("Static method");

        System.out.println(
                "Total tutors created: " + Tutor.getTotalTutors()
        );
        scanner.close();
    }
}
