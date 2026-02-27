package Predicate;

import java.util.function.Predicate;
import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        /*
        ============================================================
        PREDICATE INTERFACE - COMPLETE GUIDE
        ============================================================

        Predicate<T>

        T → Input type
        Return type → boolean

        Used for:
        ✔ Condition checking
        ✔ Filtering
        ✔ Stream API
        ✔ Business rules
        */


        // ============================================================
        // 1️⃣ ABSTRACT METHOD → test(T t)
        // ============================================================

        /*
        boolean test(T t)

        ✔ Ye main abstract method hai
        ✔ Lambda isi ko implement karta hai
        ✔ True / False return karta hai
        */

        Predicate<Integer> salaryGreaterThanOneLac = x -> x > 100000;

        System.out.println("test() Example:");
        System.out.println(salaryGreaterThanOneLac.test(10000000)); // true

        int salary = 90;
        if (salaryGreaterThanOneLac.test(salary)) {
            System.out.println("High Salary");
        } else {
            System.out.println("Low Salary");
        }



        // ============================================================
        // 2️⃣ DEFAULT METHOD → and()
        // ============================================================

        /*
        Predicate<T> and(Predicate<? super T> other)

        ✔ Dono condition true honi chahiye
        ✔ Logical AND
        */

        Predicate<Integer> isEven = x -> x % 2 == 0;
        Predicate<Integer> greaterThan10 = x -> x > 10;

        Predicate<Integer> evenAndGreaterThan10 = isEven.and(greaterThan10);

        System.out.println("\nand() Example:");
        System.out.println(evenAndGreaterThan10.test(20)); // true
        System.out.println(evenAndGreaterThan10.test(8));  // false



        // ============================================================
        // 3️⃣ DEFAULT METHOD → or()
        // ============================================================

        /*
        Predicate<T> or(Predicate<? super T> other)

        ✔ Koi ek condition true ho toh true
        ✔ Logical OR
        */

        Predicate<Integer> evenOrGreaterThan10 = isEven.or(greaterThan10);

        System.out.println("\nor() Example:");
        System.out.println(evenOrGreaterThan10.test(8));   // true
        System.out.println(evenOrGreaterThan10.test(15));  // true
        System.out.println(evenOrGreaterThan10.test(3));   // false



        // ============================================================
        // 4️⃣ DEFAULT METHOD → negate()
        // ============================================================

        /*
        Predicate<T> negate()

        ✔ Opposite result deta hai
        ✔ Logical NOT
        */

        Predicate<Integer> isOdd = isEven.negate();

        System.out.println("\nnegate() Example:");
        System.out.println(isOdd.test(10)); // false
        System.out.println(isOdd.test(7));  // true



        // ============================================================
        // 5️⃣ STATIC METHOD → isEqual()
        // ============================================================

        /*
        static <T> Predicate<T> isEqual(Object targetRef)

        ✔ equals() internally use karta hai
        ✔ Check karta hai value equal hai ya nahi
        */

        Predicate<String> checkName = Predicate.isEqual("Ankit");

        System.out.println("\nisEqual() Example:");
        System.out.println(checkName.test("Ankit")); // true
        System.out.println(checkName.test("Rahul")); // false



        // ============================================================
        // 6️⃣ String Predicate Example
        // ============================================================

        /*
        Check:
        ✔ String starts with 'a'
        ✔ String ends with 't'
        */

        Predicate<String> startsWithA =
                name -> name.toLowerCase().charAt(0) == 'a';

        Predicate<String> endsWithT =
                name -> name.toLowerCase().charAt(name.length() - 1) == 't';

        System.out.println("\nString and() Example:");
        System.out.println(startsWithA.and(endsWithT).test("Ankit")); // true

        System.out.println("\nString or() Example:");
        System.out.println(startsWithA.or(endsWithT).test("Ankit")); // true

        System.out.println("\nString negate() Example:");
        System.out.println(startsWithA.negate().test("Ankit")); // false



        // ============================================================
        // 7️⃣ List Filtering Example
        // ============================================================

        List<Integer> numbers = Arrays.asList(1,2,3,4,5,6,7,8,9,10);

        System.out.println("\nEven Numbers:");
        for (Integer num : numbers) {
            if (isEven.test(num)) {
                System.out.print(num + " ");
            }
        }



        // ============================================================
        // 8️⃣ Custom Object Predicate Example
        // ============================================================

        Student s1 = new Student("Ankit", 1);
        Student s2 = new Student("Ram", 2);

        /*
        Predicate<Student>
        Check karo student id > 1
        */

        Predicate<Student> studentPredicate =
                student -> student.getId() > 1;

        System.out.println("\n\nStudent Predicate Example:");
        System.out.println(studentPredicate.test(s1)); // false
        System.out.println(studentPredicate.test(s2)); // true
    }



    // ============================================================
    // STATIC INNER CLASS (Single File Solution)
    // ============================================================

    private static class Student {

        private String name;
        private int id;

        public Student(String name, int id) {
            this.name = name;
            this.id = id;
        }

        public int getId() {
            return id;
        }

        @Override
        public String toString() {
            return "Student{name='" + name + "', id=" + id + "}";
        }
    }
}