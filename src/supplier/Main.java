package supplier;

import java.util.function.Supplier;
import java.util.Random;
import java.util.stream.Stream;
import java.util.List;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {

        /*
         * ==============================
         * 1️⃣ Basic Supplier Example
         * ==============================
         * Method used: get()
         * Work: Returns value without taking input
         */
        Supplier<String> supplier1 = () -> "Hello Ankit";
        System.out.println("Basic Supplier: " + supplier1.get());

        System.out.println("------------------------");

        /*
         * ==============================
         * 2️⃣ Random Number Supplier
         * ==============================
         * Method used: get()
         * Work: Generates random value each time
         */
        Supplier<Integer> randomSupplier = () -> new Random().nextInt(100);
        System.out.println("Random Number: " + randomSupplier.get());

        System.out.println("------------------------");

        /*
         * ==============================
         * 3️⃣ Object Creation Supplier
         * ==============================
         * Method used: get()
         * Work: Creates new object whenever called
         */
        Supplier<StringBuilder> builderSupplier = () -> new StringBuilder("Java 8");
        System.out.println("Object Created: " + builderSupplier.get());

        System.out.println("------------------------");

        /*
         * ==============================
         * 4️⃣ Method Reference Example
         * ==============================
         * Method used: get()
         * Work: Calls Math.random() using method reference
         */
        Supplier<Double> mathRandom = Math::random;
        System.out.println("Math Random: " + mathRandom.get());

        System.out.println("------------------------");

        /*
         * ==============================
         * 5️⃣ Using Supplier with Stream.generate()
         * ==============================
         * Stream.generate() internally uses Supplier
         */
        List<Integer> randomNumbers = Stream
                .generate(() -> new Random().nextInt(50))
                .limit(5)
                .collect(Collectors.toList());

        System.out.println("Random List: " + randomNumbers);
    }
}
