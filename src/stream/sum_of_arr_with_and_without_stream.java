package stream;
import java.util.*;
import java.util.stream.*;

public class sum_of_arr_with_and_without_stream {

    public static void main(String[] args) {

        // -------- Imperative Approach --------
        int[] array = {1, 2, 3, 4, 5};
        int sumImperative = 0;

        for (int i = 0; i < array.length; i++) {
            if (array[i] % 2 == 0) {
                sumImperative += array[i];
            }
        }

        System.out.println("Sum of even numbers (Imperative): " + sumImperative);


        // -------- Stream Approach --------
        int sumStream = Arrays.stream(array)   // IntStream create hota hai
                              .filter(n -> n % 2 == 0)  // even numbers filter
                              .sum();   // terminal operation

        System.out.println("Sum of even numbers (Stream): " + sumStream);
    }
}