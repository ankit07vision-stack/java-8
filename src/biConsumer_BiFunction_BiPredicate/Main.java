package biConsumer_BiFunction_BiPredicate;

import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;

public class Main {

    public static void main(String[] args) {

        /*
         * ======================================================
         * 1️⃣ BiConsumer
         * ======================================================
         * Definition:
         * Takes two input arguments and returns no result.
         *
         * Methods:
         * - accept(T t, U u)  -> Abstract Method
         * - andThen()         -> Default Method
         */

        System.out.println("====== BiConsumer Example ======");

        BiConsumer<String, Integer> student =
                (name, age) ->
                        System.out.println("Name: " + name + ", Age: " + age);

        student.accept("Ankit", 22);

        BiConsumer<String, Integer> eligibility =
                (name, age) ->
                        System.out.println("Eligible: " + (age >= 18));

        BiConsumer<String, Integer> combinedConsumer =
                student.andThen(eligibility);

        combinedConsumer.accept("Rahul", 17);

        System.out.println();


        /*
         * ======================================================
         * 2️⃣ BiFunction
         * ======================================================
         * Definition:
         * Takes two input arguments and returns a result.
         *
         * Methods:
         * - apply(T t, U u)   -> Abstract Method
         * - andThen()         -> Default Method
         */

        System.out.println("====== BiFunction Example ======");

        BiFunction<Integer, Integer, Integer> add =
                (a, b) -> a + b;

        System.out.println("Sum: " + add.apply(10, 20));

        BiFunction<Integer, Integer, String> multiplyAndConvert =
                ((BiFunction<Integer, Integer, Integer>) (a, b) -> a * b)
                        .andThen(result -> "Multiplication Result: " + result);

        System.out.println(multiplyAndConvert.apply(5, 4));

        System.out.println();


        /*
         * ======================================================
         * 3️⃣ BiPredicate
         * ======================================================
         * Definition:
         * Takes two input arguments and returns boolean result.
         *
         * Methods:
         * - test(T t, U u)    -> Abstract Method
         * - and()             -> Default Method
         * - or()              -> Default Method
         * - negate()          -> Default Method
         */

        System.out.println("====== BiPredicate Example ======");

        BiPredicate<Integer, Integer> checkSum =
                (a, b) -> (a + b) > 50;

        System.out.println("Sum > 50: " + checkSum.test(30, 25));

        BiPredicate<Integer, Integer> bothEven =
                (a, b) -> a % 2 == 0 && b % 2 == 0;

        BiPredicate<Integer, Integer> combinedPredicate =
                checkSum.and(bothEven);

        System.out.println("Combined (Sum>50 AND Both Even): "
                + combinedPredicate.test(40, 20));

        System.out.println("Negated Check: "
                + checkSum.negate().test(10, 20));
    }
}