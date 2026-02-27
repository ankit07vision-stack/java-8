package stream;
import java.util.*;
import java.util.stream.*;

public class stream_Operation {

    public static void main(String[] args) {

        /* ================= STREAM PIPELINE ================= */

        List<Integer> resultList = Stream.iterate(0, x -> x + 1) // infinite stream starting from 0, increment by 1
                .limit(101)                                      // restrict to 0–100
                .skip(1)                                         // remove first element (0)
                .filter(x -> x % 2 == 0)                          // keep only even numbers
                .map(x -> x / 10)                                 // divide each number by 10
                .distinct()                                       // remove duplicates
                .sorted()                                         // sort in ascending order
                .peek(x -> System.out.println("Processing: " + x))// debug: print elements while flowing
                .collect(Collectors.toList());                    // terminal: convert to List

        System.out.println("Collected List: " + resultList);



        /* ================= MIN ================= */

        Optional<Integer> min = Stream.iterate(0, x -> x + 1) // create stream
                .limit(101)                                   // limit size
                .skip(1)                                       // skip first element
                .filter(x -> x % 2 == 0)                       // even numbers only
                .map(x -> x / 10)                              // divide by 10
                .distinct()                                    // remove duplicates
                .min(Integer::compareTo);                      // terminal: find minimum value

        System.out.println("Min: " + min.get());                // get value from Optional



        /* ================= MAX ================= */

        Optional<Integer> max = Stream.iterate(0, x -> x + 1)
                .limit(101)
                .skip(1)
                .filter(x -> x % 2 == 0)
                .map(x -> x / 10)
                .distinct()
                .max(Integer::compareTo);                      // terminal: find maximum value

        System.out.println("Max: " + max.get());



        /* ================= COUNT ================= */

        long count = Stream.iterate(0, x -> x + 1)
                .limit(101)
                .skip(1)
                .filter(x -> x % 2 == 0)
                .map(x -> x / 10)
                .distinct()
                .count();                                      // terminal: count total elements

        System.out.println("Count: " + count);



        /* ================= FIND FIRST ================= */

        Optional<Integer> first = Stream.iterate(0, x -> x + 1)
                .limit(101)
                .skip(1)
                .filter(x -> x % 2 == 0)
                .map(x -> x / 10)
                .distinct()
                .sorted()
                .findFirst();                                  // terminal: get first element

        System.out.println("First Element: " + first.get());
    }
}