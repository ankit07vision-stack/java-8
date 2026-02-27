package optional;

import java.util.Optional;

public class Main {

    public static void main(String[] args) {

        /* ================= CREATION METHODS ================= */

        Optional<String> opt1 = Optional.of("Ankit");              // of() → use when value is definitely NOT null
        Optional<String> opt2 = Optional.ofNullable(null);         // ofNullable() → safe, handles null
        Optional<String> opt3 = Optional.empty();                  // empty() → creates empty Optional



        /* ================= CHECKING VALUE ================= */

        System.out.println(opt1.isPresent());                      // isPresent() → true if value exists
        System.out.println(opt2.isEmpty());                        // isEmpty() → true if value absent (Java 11+)



        /* ================= GET VALUE ================= */

        System.out.println(opt1.get());                            // get() → returns value (throws exception if empty)



        /* ================= DEFAULT VALUE METHODS ================= */

        String value1 = opt2.orElse("Default Value");              // orElse() → return default if value absent
        System.out.println(value1);

        String value2 = opt2.orElseGet(() -> "Generated Value");   // orElseGet() → Supplier executed only if absent
        System.out.println(value2);

        String value3 = opt1.orElseThrow(() ->                     // orElseThrow() → throws exception if empty
                new RuntimeException("Value not found"));
        System.out.println(value3);



        /* ================= CONDITIONAL EXECUTION ================= */

        opt1.ifPresent(v -> System.out.println(v));                // ifPresent() → runs lambda only if value present

        opt2.ifPresentOrElse(                                      // ifPresentOrElse() → two cases handling
                v -> System.out.println(v),
                () -> System.out.println("No value present")
        );



        /* ================= TRANSFORMATION METHODS ================= */

        Optional<String> upper = opt1.map(String::toUpperCase);    // map() → transform value if present
        System.out.println(upper.get());

        Optional<String> filtered = opt1.filter(v -> v.length() > 3); // filter() → keep value only if condition true
        System.out.println(filtered.isPresent());

        Optional<String> flatMapped = opt1.flatMap(v ->            // flatMap() → used when mapping returns Optional
                Optional.of(v + " Kumar"));
        System.out.println(flatMapped.get());



        /* ================= STREAM SUPPORT ================= */

        long count = opt1.stream().count();                        // stream() → converts Optional to Stream (0 or 1 element)
        System.out.println(count);
    }
}