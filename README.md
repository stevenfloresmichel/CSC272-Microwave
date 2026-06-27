# CSC272 — Microwave & Person/Student/Instructor

Two Java problems for CSC272, kept together in one project.

```
CSC272-Microwave/
├── .project        # Eclipse project metadata
├── .classpath      # Eclipse build path (src -> bin, default JRE)
├── README.md
└── src/
    ├── Microwave.java     # Problem 1
    ├── Person.java        # Problem 2 (superclass)
    ├── Student.java       # Problem 2 (subclass)
    ├── Instructor.java    # Problem 2 (subclass)
    └── PersonTest.java    # Problem 2 (test program)
```

---

## Problem 1 — Simplified Microwave

A class that simulates a microwave control panel with four buttons, each
implemented as a method.

| Button | Method | What it does |
|--------|--------|--------------|
| +30 seconds | `addThirtySeconds()` | Adds 30 seconds to the timer |
| Power | `togglePowerLevel()` | Switches power level between 1 and 2 |
| Start | `start()` | Prints `Cooking for N seconds at level L` |
| Reset | `reset()` | Clears the timer and returns power to level 1 |

`main` tests all four buttons in meaningful combinations with clear messages.

**Run it:**

```bash
javac src/*.java -d bin
java -cp bin Microwave
```

---

## Problem 2 — Person, Student, Instructor

An inheritance example:

- **`Person`** — superclass with a `name` and a `yearOfBirth`.
- **`Student`** — subclass of `Person` that adds a `major`.
- **`Instructor`** — subclass of `Person` that adds a `salary`.

Each class declares its fields, a constructor, and an overridden `toString`.
The subclass constructors call `super(...)` to reuse the `Person` constructor.
`PersonTest` is a separate test program that creates one of each and prints
them — both directly and through a `Person[]` array to demonstrate
polymorphism.

**Run it:**

```bash
javac src/*.java -d bin
java -cp bin PersonTest
```

**Example output:**

```
--- Each object printed with its own toString ---
Person[name=Pat Generic, yearOfBirth=1990]
Student[name=Steven Flores, yearOfBirth=2002, major=Computer Science]
Instructor[name=Dr. Smith, yearOfBirth=1975, salary=85000.0]

--- Same objects through a Person[] array (polymorphism) ---
Person[name=Pat Generic, yearOfBirth=1990]
Student[name=Steven Flores, yearOfBirth=2002, major=Computer Science]
Instructor[name=Dr. Smith, yearOfBirth=1975, salary=85000.0]
```

---

## Opening in Eclipse

**File → Import → Git → Projects from Git → Clone URI**, paste this repo's URL,
and Eclipse imports it as a ready-to-run Java project. To run a program,
select either `Microwave.java` or `PersonTest.java` in the Package Explorer,
then **Run As → Java Application**.
