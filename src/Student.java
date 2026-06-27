/*
 * Student.java
 * CSC272 - Student and Instructor (Problem 2)
 *
 * SUBCLASS of Person. A Student is a Person who also has a major.
 * 'extends Person' means Student inherits name and yearOfBirth.
 */
public class Student extends Person {

    private String major;

    // The constructor passes name and yearOfBirth up to the Person constructor
    // with super(...), then sets the Student-specific field 'major'.
    public Student(String name, int yearOfBirth, String major) {
        super(name, yearOfBirth);
        this.major = major;
    }

    public String getMajor() {
        return major;
    }

    // Override toString to include the inherited fields plus the major.
    // getName()/getYearOfBirth() are inherited from Person.
    @Override
    public String toString() {
        return "Student[name=" + getName()
                + ", yearOfBirth=" + getYearOfBirth()
                + ", major=" + major + "]";
    }
}
