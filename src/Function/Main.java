package Function;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

public class Main {

    public static void main(String[] args) {

        /*
        =============================================================
        FUNCTION INTERFACE EXPLANATION
        =============================================================
        Function<T, R>

        T = Input Type
        R = Return Type

        Main Method inside Function:
        R apply(T t);

        Default Methods:
        andThen()
        compose()

        Static Method:
        identity()
        =============================================================
        */


        // =============================================================
        // 1️⃣ APPLY() → Main Abstract Method
        // =============================================================

        // Ye lambda apply() method ko implement kar raha hai
        // Input: String
        // Output: Length of String (Integer)

        Function<String, Integer> getLength = x -> x.length();

        // Yaha actual execution ho raha hai
        // apply("Ankit") → "Ankit".length() → 5
        System.out.println("apply() Example:");
        System.out.println(getLength.apply("Ankit"));



        // =============================================================
        // 2️⃣ andThen() → Current → After
        // =============================================================

        // multiplyBy2 function
        // Input: Integer
        // Output: Integer (value * 2)
        Function<Integer, Integer> multiplyBy2 = x -> 2 * x;

        // cube function
        // Input: Integer
        // Output: Integer (x^3)
        Function<Integer, Integer> cube = x -> x * x * x;

        /*
        andThen() ka flow:
        Pehle current function chalega
        Fir uska result next function me jayega

        multiplyBy2.andThen(cube)
        Flow:
        3 → multiplyBy2(3) = 6
        6 → cube(6) = 216
        */

        System.out.println("\nandThen Examples:");
        System.out.println(multiplyBy2.andThen(cube).apply(3)); // 216

        /*
        cube.andThen(multiplyBy2)
        Flow:
        3 → cube(3) = 27
        27 → multiplyBy2(27) = 54
        */
        System.out.println(cube.andThen(multiplyBy2).apply(3)); // 54



        // =============================================================
        // 3️⃣ compose() → Before → Current
        // =============================================================

        /*
        compose() ka flow:
        Pehle parameter wala function chalega
        Fir current function chalega

        multiplyBy2.compose(cube)

        Flow:
        3 → cube(3) = 27
        27 → multiplyBy2(27) = 54
        */

        System.out.println("\ncompose Example:");
        System.out.println(multiplyBy2.compose(cube).apply(3)); // 54



        // =============================================================
        // 4️⃣ identity() → Same Input Return
        // =============================================================

        /*
        identity() ek static method hai
        Jo input mile wahi return karta hai
        */

        Function<String, String> identityFunction = Function.identity();

        System.out.println("\nidentity Example:");
        System.out.println(identityFunction.apply("Ankit"));



        // =============================================================
        // 5️⃣ String andThen Example
        // =============================================================

        // Convert string to uppercase
        Function<String, String> toUpper = s -> s.toUpperCase();

        // First 3 letters nikalna
        Function<String, String> firstThree = s -> s.substring(0, 3);

        /*
        Flow:
        "Ankit"
        → toUpper() = "ANKIT"
        → firstThree() = "ANK"
        */

        System.out.println("\nString andThen Example:");
        System.out.println(toUpper.andThen(firstThree).apply("Ankit"));



        // =============================================================
        // 6️⃣ Student Filtering Example
        // =============================================================

        /*
        Yaha hum ek Function bana rahe hain
        Jo List<Student> lega
        Aur filtered List<Student> return karega
        */

        Function<String, String> prefix = s -> s.substring(0, 3);

        Function<List<Student>, List<Student>> studentsWithAnkPrefix = list -> {

            List<Student> result = new ArrayList<>();

            for (Student s : list) {

                // Agar student name ka first 3 letters "Ank" hai
                if (prefix.apply(s.getName()).equalsIgnoreCase("Ank")) {
                    result.add(s);
                }
            }

            return result;
        };

        // Students create kar rahe hain
        Student s1 = new Student(1, "Ankit");
        Student s2 = new Student(2, "Ankush");
        Student s3 = new Student(3, "Rahul");

        List<Student> students = Arrays.asList(s1, s2, s3);

        // Filtering apply ho raha hai
        List<Student> filtered = studentsWithAnkPrefix.apply(students);

        System.out.println("\nFiltered Students:");
        System.out.println(filtered);
    }



    // =============================================================
    // STATIC INNER CLASS
    // =============================================================

    private static class Student {

        private int id;
        private String name;

        public Student(int id, String name) {
            this.id = id;
            this.name = name;
        }

        public String getName() {
            return name;
        }

        // List print karte waqt ye automatically call hota hai
        @Override
        public String toString() {
            return "Student{id=" + id + ", name='" + name + "'}";
        }
    }
}