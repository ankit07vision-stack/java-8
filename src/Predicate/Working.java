package Predicate;

import java.util.function.Predicate;
import java.util.Arrays;
import java.util.List;

public class Working {

    public static void main(String[] args) {

        /*
        =============================================================
        PREDICATE INTERFACE (java.util.function.Predicate)
        =============================================================

        Predicate<T>

        T = Input type
        Return type = boolean (true / false)

        Used for:
        ✔ Conditions check karne ke liye
        ✔ Filtering logic me
        ✔ Stream API me
        */

        // =============================================================
        // 1️⃣ ABSTRACT METHOD → test()
        // =============================================================

        /*
        boolean test(T t)

        ✔ Ye main abstract method hai
        ✔ Lambda isi ko implement karta hai
        ✔ Input leta hai aur boolean return karta hai
        */

        Predicate<Integer> isEven = x -> x % 2 == 0;

        System.out.println("test() Example:");
        System.out.println(isEven.test(10));  // true
        System.out.println(isEven.test(7));   // false



        // =============================================================
        // 2️⃣ DEFAULT METHOD → and()
        // =============================================================

        /*
        Predicate<T> and(Predicate<? super T> other)

        ✔ Dono condition true honi chahiye
        ✔ Logical AND operation
        */

        Predicate<Integer> greaterThan5 = x -> x > 5;

        Predicate<Integer> evenAndGreaterThan5 = isEven.and(greaterThan5);

        System.out.println("\nand() Example:");
        System.out.println(evenAndGreaterThan5.test(8));  // true
        System.out.println(evenAndGreaterThan5.test(4));  // false



        // =============================================================
        // 3️⃣ DEFAULT METHOD → or()
        // =============================================================

        /*
        Predicate<T> or(Predicate<? super T> other)

        ✔ Koi ek condition true ho toh true
        ✔ Logical OR operation
        */

        Predicate<Integer> evenOrGreaterThan5 = isEven.or(greaterThan5);

        System.out.println("\nor() Example:");
        System.out.println(evenOrGreaterThan5.test(4));   // true
        System.out.println(evenOrGreaterThan5.test(7));   // true
        System.out.println(evenOrGreaterThan5.test(3));   // false



        // =============================================================
        // 4️⃣ DEFAULT METHOD → negate()
        // =============================================================

        /*
        Predicate<T> negate()

        ✔ Opposite result deta hai
        ✔ Logical NOT operation
        */

        Predicate<Integer> isOdd = isEven.negate();

        System.out.println("\nnegate() Example:");
        System.out.println(isOdd.test(10));  // false
        System.out.println(isOdd.test(7));   // true



        // =============================================================
        // 5️⃣ STATIC METHOD → isEqual()
        // =============================================================

        /*
        static <T> Predicate<T> isEqual(Object targetRef)

        ✔ Check karta hai value equal hai ya nahi
        ✔ equals() internally use karta hai
        */

        Predicate<String> checkName = Predicate.isEqual("Ankit");

        System.out.println("\nisEqual() Example:");
        System.out.println(checkName.test("Ankit"));  // true
        System.out.println(checkName.test("Rahul"));  // false



        // =============================================================
        // 6️⃣ Real Life Filtering Example
        // =============================================================

        List<String> names = Arrays.asList("Ankit", "Rahul", "Ankush", "Aman");

        // Condition: Name starts with "An"
        Predicate<String> startsWithAn = name -> name.startsWith("An");

        System.out.println("\nFiltering Example:");

        for (String name : names) {
            if (startsWithAn.test(name)) {
                System.out.println(name);
            }
        }
    }
}