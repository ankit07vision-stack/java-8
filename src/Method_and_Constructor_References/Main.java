package Method_and_Constructor_References;

import java.util.*;
import java.util.function.*;

/*
 * This single file demonstrates:
 * 1. Static Method Reference
 * 2. Instance Method Reference (Particular Object)
 * 3. Instance Method Reference (Arbitrary Object Type)
 * 4. Constructor Reference (No-Arg)
 * 5. Constructor Reference (Parameterized)
 */

public class Main {

    /* =====================================================
       1️⃣ STATIC METHOD REFERENCE
       Syntax: ClassName::staticMethod
       ===================================================== */

    // Static method
    public static int square(int x) {
        return x * x;
    }

    /* =====================================================
       2️⃣ INSTANCE METHOD REFERENCE (Particular Object)
       Syntax: objectName::instanceMethod
       ===================================================== */

    // Instance method
    public String greet() {
        return "Hello from instance method!";
    }

    /* =====================================================
       4️⃣ CONSTRUCTOR REFERENCE CLASSES
       ===================================================== */

    static class Student {

        String name;

        // No-arg constructor
        public Student() {
            System.out.println("Student object created using NO-ARG constructor");
        }

        // Parameterized constructor
        public Student(String name) {
            this.name = name;
            System.out.println("Student object created for: " + name);
        }
    }

    /* =====================================================
       MAIN METHOD
       ===================================================== */

    public static void main(String[] args) {

        /* -----------------------------------------------------
           1️⃣ Static Method Reference
           Lambda: x -> Main.square(x)
           Method Ref: Main::square
        ------------------------------------------------------ */

        Function<Integer, Integer> squareFunction = Main::square;

        System.out.println("Square of 5: " + squareFunction.apply(5));



        /* -----------------------------------------------------
           2️⃣ Instance Method Reference (Particular Object)
           Lambda: () -> obj.greet()
           Method Ref: obj::greet
        ------------------------------------------------------ */

        Main obj = new Main();

        Supplier<String> greetingSupplier = obj::greet;

        System.out.println(greetingSupplier.get());



        /* -----------------------------------------------------
           3️⃣ Instance Method Reference (Arbitrary Object Type)
           Lambda: x -> System.out.println(x)
           Method Ref: System.out::println
        ------------------------------------------------------ */

        List<String> names = Arrays.asList("Ankit", "Rahul", "Aman");

        System.out.println("Printing list using method reference:");
        names.forEach(System.out::println);



        /* -----------------------------------------------------
           4️⃣ Constructor Reference (No-Arg)
           Lambda: () -> new Student()
           Method Ref: Student::new
        ------------------------------------------------------ */

        Supplier<Student> studentSupplier = Student::new;

        studentSupplier.get();   // Creates object



        /* -----------------------------------------------------
           5️⃣ Constructor Reference (Parameterized)
           Lambda: name -> new Student(name)
           Method Ref: Student::new
        ------------------------------------------------------ */

        Function<String, Student> studentFunction = Student::new;

        studentFunction.apply("Ankit Kumar");
    }
}