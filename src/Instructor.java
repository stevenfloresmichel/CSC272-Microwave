/*
 * Instructor.java
 * CSC272 - Student and Instructor (Problem 2)
 *
 * SUBCLASS of Person. An Instructor is a Person who also has a salary.
 */
public class Instructor extends Person {

    private double salary;

    // Pass the shared fields up to Person via super(...), then set the salary.
    public Instructor(String name, int yearOfBirth, double salary) {
        super(name, yearOfBirth);
        this.salary = salary;
    }

    public double getSalary() {
        return salary;
    }

    // Override toString to include the inherited fields plus the salary.
    @Override
    public String toString() {
        return "Instructor[name=" + getName()
                + ", yearOfBirth=" + getYearOfBirth()
                + ", salary=" + salary + "]";
    }
}
