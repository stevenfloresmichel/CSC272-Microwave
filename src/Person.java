/*
 * Person.java
 * CSC272 - Student and Instructor (Problem 2)
 *
 * SUPERCLASS. A Person has a name and a year of birth. Student and Instructor
 * both inherit these fields and behavior from this class.
 */
public class Person {

    private String name;
    private int yearOfBirth;

    // Constructor: every Person is created with a name and a year of birth.
    public Person(String name, int yearOfBirth) {
        this.name = name;
        this.yearOfBirth = yearOfBirth;
    }

    // Accessors so the subclasses (and test code) can read these private fields.
    public String getName() {
        return name;
    }

    public int getYearOfBirth() {
        return yearOfBirth;
    }

    // toString describes a Person as text. Subclasses override this to add
    // their own extra information.
    @Override
    public String toString() {
        return "Person[name=" + name + ", yearOfBirth=" + yearOfBirth + "]";
    }
}
