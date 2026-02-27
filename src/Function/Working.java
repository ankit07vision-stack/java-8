package Function;

import java.util.function.Function;

public class Working {

    public static void main(String[] args) {

        /*
        ==========================================================
        FUNCTION INTERFACE (java.util.function.Function)
        ==========================================================

        Syntax:
        Function<T, R>

        T → Input type
        R → Return type
        */


        // ==========================================================
        // 1️⃣ ABSTRACT METHOD → apply()
        // ==========================================================

        /*
        Method:
        R apply(T t);

        ✔ Main abstract method
        ✔ Lambda isi ko implement karta hai
        ✔ Input leta hai aur output return karta hai
        */

        Function<String, Integer> getLength = str -> str.length();

        System.out.println("apply() Result:");
        System.out.println(getLength.apply("Vipul"));   // 5



        // ==========================================================
        // 2️⃣ DEFAULT METHOD → andThen()
        // ==========================================================

        /*
        Method:
        default <V> Function<T, V> andThen(Function<? super R, ? extends V> after)

        ✔ Pehle current function chalega
        ✔ Fir uska result next function me jayega
        ✔ Function chaining ke liye use hota hai
        */

        Function<String, Integer> lengthFunction = s -> s.length();
        Function<Integer, Integer> multiplyBy2 = x -> x * 2;

        Function<String, Integer> combined = lengthFunction.andThen(multiplyBy2);

        System.out.println("\nandThen() Result:");
        System.out.println(combined.apply("Vipul"));  // (5 * 2 = 10)



        // ==========================================================
        // 3️⃣ DEFAULT METHOD → compose()
        // ==========================================================

        /*
        Method:
        default <V> Function<V, R> compose(Function<? super V, ? extends T> before)

        ✔ Pehle 'before' function chalega
        ✔ Fir current function chalega
        ✔ Order andThen ka opposite hota hai
        */

        Function<Integer, Integer> add5 = x -> x + 5;
        Function<Integer, Integer> square = x -> x * x;

        Function<Integer, Integer> composed = square.compose(add5);

        System.out.println("\ncompose() Result:");
        System.out.println(composed.apply(5));   // (5+5)^2 = 100



        // ==========================================================
        // 4️⃣ STATIC METHOD → identity()
        // ==========================================================

        /*
        Method:
        static <T> Function<T, T> identity()

        ✔ Jo input mile wahi return karta hai
        ✔ Mostly Streams me use hota hai
        */

        Function<String, String> identityFunction = Function.identity();

        System.out.println("\nidentity() Result:");
        System.out.println(identityFunction.apply("Vipul"));  // Vipul
    }
}