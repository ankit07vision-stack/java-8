package stream;
import java.util.*;
import java.util.stream.*;

/*
 * This program demonstrates different ways to create Stream in Java 8+
 * 
 * 1. From Collection (list.stream())
 * 2. From Arrays (Arrays.stream())
 * 3. Using Stream.of()
 * 4. Using Stream.iterate()
 * 5. Using Stream.generate()
 * 6. From Primitive Streams (IntStream, LongStream, DoubleStream)
 * 7. From String characters
 * 8. Using Stream.builder()
 */

public class ways_to_create_stream {

    public static void main(String[] args) {

        /* =====================================================
           1️⃣ Creating Stream from Collection
           Defined in Collection interface (default method stream())
        ===================================================== */

        List<String> list = Arrays.asList("apple", "banana", "cherry");
        Stream<String> streamFromList = list.stream();
        streamFromList.forEach(System.out::println);



        /* =====================================================
           2️⃣ Creating Stream from Array
           Arrays.stream() method
        ===================================================== */

        String[] array = {"dog", "cat", "lion"};
        Stream<String> streamFromArray = Arrays.stream(array);
        streamFromArray.forEach(System.out::println);



        /* =====================================================
           3️⃣ Creating Stream using Stream.of()
        ===================================================== */

        Stream<String> streamOf = Stream.of("A", "B", "C");
        streamOf.forEach(System.out::println);



        /* =====================================================
           4️⃣ Creating Infinite Stream using iterate()
           iterate(seed, unaryOperator)
        ===================================================== */

        Stream<Integer> iterateStream =
                Stream.iterate(1, n -> n + 1).limit(5);

        iterateStream.forEach(System.out::println);



        /* =====================================================
           5️⃣ Creating Infinite Stream using generate()
           generate(Supplier)
        ===================================================== */

        Stream<Double> randomStream =
                Stream.generate(Math::random).limit(3);

        randomStream.forEach(System.out::println);



        /* =====================================================
           6️⃣ Primitive Streams
           IntStream, LongStream, DoubleStream
        ===================================================== */

        IntStream intStream = IntStream.of(1, 2, 3, 4);
        intStream.forEach(System.out::println);

        IntStream rangeStream = IntStream.range(1, 5);
        rangeStream.forEach(System.out::println);



        /* =====================================================
           7️⃣ Stream from String (Characters)
        ===================================================== */

        String name = "ANKIT";
        Stream<Character> charStream =
                name.chars()
                    .mapToObj(c -> (char) c);

        charStream.forEach(System.out::println);



        /* =====================================================
           8️⃣ Using Stream.builder()
        ===================================================== */

        Stream<String> builderStream =
                Stream.<String>builder()
                      .add("X")
                      .add("Y")
                      .add("Z")
                      .build();

        builderStream.forEach(System.out::println);



        /* =====================================================
           9️⃣ Empty Stream
        ===================================================== */

        Stream<String> emptyStream = Stream.empty();
        System.out.println("Empty stream created successfully.");
    }
}