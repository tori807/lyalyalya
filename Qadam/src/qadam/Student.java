package qadam;

public class Student {
    private String name;
    private int age;
    private int grade;
    private double balance;

    public Student() {
        this.name = "Unknown";
        this.age = 0;
        this.grade = 0;
        this.balance = 0.0;
    }

    public Student(String name, int age,
                   int grade, double balance) {
        this.name = name;
        this.age = age;
        this.grade = grade;
        this.balance = balance;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        if (age > 0) {
            this.age = age;
        }
    }

    public void setGrade(int grade) {
        if (grade >= 1 && grade <= 11) {
            this.grade = grade;
        }
    }

    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        }
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public int getGrade() {
        return grade;
    }

    public double getBalance() {
        return balance;
    }

    public String displayInfo() {
        return "Student: " + name +
                "\nAge: " + age +
                "\nGrade: " + grade +
                "\nBalance: " + balance;
    }

    public void addBalance(double amount) {
        if (amount > 0) {
            this.balance += amount;
        }
    }
}
