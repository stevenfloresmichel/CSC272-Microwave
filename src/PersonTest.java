/*
 * PersonTest.java
 * CSC272 - Student and Instructor (Problem 2)
 *
 * Separate test program that creates a Person, a Student, and an Instructor
 * and prints each one using its toString method.
 */
public class PersonTest {
    public static void main(String[] args) {

        // Create one object of each class. Student and Instructor reuse the
        // inherited name/yearOfBirth and add their own field.
        Person     person     = new Person("Pat Generic", 1990);
        Student    student    = new Student("Steven Flores", 2002, "Computer Science");
        Instructor instructor = new Instructor("Dr. Smith", 1975, 85000.0);

        System.out.println("--- Each object printed with its own toString ---");
        System.out.println(person);      // uses Person.toString
        System.out.println(student);     // uses Student.toString
        System.out.println(instructor);  // uses Instructor.toString

        // Polymorphism: a Student IS-A Person and an Instructor IS-A Person,
        // so they can all be stored in a Person[] array. Java automatically
        // calls the correct overridden toString for each actual object.
        System.out.println("\n--- Same objects through a Person[] array (polymorphism) ---");
        Person[] people = { person, student, instructor };
        for (Person p : people) {
            System.out.println(p);
        }
    }
}
