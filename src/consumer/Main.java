package consumer;

import java.util.function.Consumer;
import java.util.Arrays;
import java.util.List;

import java.util.function.Consumer;
import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        /*
         * ==================================
         * 1️⃣ Basic Consumer Example
         * ==================================
         * Method used: accept()
         * Work: Takes input and performs action (no return value)
         */
        Consumer<String> consumer1 = name ->
                System.out.println("Hello " + name);

        consumer1.accept("Ankit");

        System.out.println("------------------------");

        /*
         * ==================================
         * 2️⃣ Using andThen() Method
         * ==================================
         * Method used: andThen()
         * Work: Chains two Consumers (executes sequentially)
         */
        Consumer<String> consumer2 = name ->
                System.out.println("Welcome " + name);

        Consumer<String> combinedConsumer =
                consumer1.andThen(consumer2);

        combinedConsumer.accept("Java");

        System.out.println("------------------------");

        /*
         * ==================================
         * 3️⃣ Method Reference Example
         * ==================================
         * accept() calls println()
         */
        Consumer<String> print = System.out::println;
        print.accept("Method Reference Example");

        System.out.println("------------------------");

        /*
         * ==================================
         * 4️⃣ Consumer with List and forEach()
         * ==================================
         * forEach() internally uses Consumer
         */
        List<Integer> numbers = Arrays.asList(10, 20, 30, 40);

        Consumer<Integer> square = num ->
                System.out.println("Square: " + (num * num));

        numbers.forEach(square);

        System.out.println("------------------------");

        /*
         * ==================================
         * 5️⃣ Direct Lambda inside forEach()
         * ==================================
         */
        numbers.forEach(num ->
                System.out.println("Value: " + num));
    }
}