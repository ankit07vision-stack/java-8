package unaryOperator_and_BinaryOperator;
import java.util.function.UnaryOperator;
import java.util.function.BinaryOperator;
import java.util.Comparator;
import java.util.function.Function;

public class Main {

    public static void main(String[] args) {

        /*
         * ======================================================
         * 1️⃣ UnaryOperator
         * ======================================================
         */

        System.out.println("====== UnaryOperator Example ======");

        // Basic UnaryOperator
        UnaryOperator<Integer> square = num -> num * num;
        System.out.println("Square of 5: " + square.apply(5));

        // Another UnaryOperator
        UnaryOperator<Integer> addTen = num -> num + 10;

        // andThen() returns Function
        Function<Integer, Integer> squareThenAdd =
                square.andThen(addTen);

        System.out.println("Square then Add 10: "
                + squareThenAdd.apply(5));

        // compose() also returns Function
        Function<Integer, Integer> addThenSquare =
                square.compose(addTen);

        System.out.println("Add 10 then Square: "
                + addThenSquare.apply(5));

        // identity()
        UnaryOperator<String> identity =
                UnaryOperator.identity();

        System.out.println("Identity: "
                + identity.apply("Java 8"));

        System.out.println();


        /*
         * ======================================================
         * 2️⃣ BinaryOperator
         * ======================================================
         */

        System.out.println("====== BinaryOperator Example ======");

        // Addition
        BinaryOperator<Integer> add =
                (a, b) -> a + b;

        System.out.println("Addition: "
                + add.apply(10, 20));

        // Multiplication
        BinaryOperator<Integer> multiply =
                (a, b) -> a * b;

        System.out.println("Multiplication: "
                + multiply.apply(5, 4));

        // minBy()
        BinaryOperator<Integer> minOperator =
                BinaryOperator.minBy(Comparator.naturalOrder());

        System.out.println("Minimum: "
                + minOperator.apply(30, 50));

        // maxBy()
        BinaryOperator<Integer> maxOperator =
                BinaryOperator.maxBy(Comparator.naturalOrder());

        System.out.println("Maximum: "
                + maxOperator.apply(30, 50));
    }
}