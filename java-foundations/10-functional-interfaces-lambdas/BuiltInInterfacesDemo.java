import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

/**
 * Demonstrates commonly used functional interfaces from java.util.function.
 */
public class BuiltInInterfacesDemo {
    public static boolean demonstrate() {
        Predicate<String> isLong = text -> text.length() >= 4;
        Consumer<String> collect = text -> System.out.println("Consumed: " + text);
        Function<String, Integer> length = String::length;
        Supplier<String> greeting = () -> "Hello from Supplier";
        BiFunction<Integer, Integer, String> describeSum =
                (left, right) -> "sum = " + (left + right);
        UnaryOperator<String> addExclamation = text -> text + "!";
        BinaryOperator<Integer> multiply = (left, right) -> left * right;

        List<String> consumed = new ArrayList<>();
        Consumer<String> captureForCheck = consumed::add;
        String supplied = greeting.get();
        captureForCheck.accept("Java");
        collect.accept(consumed.get(0));

        System.out.println("Predicate: Java is long = " + isLong.test("Java"));
        System.out.println("Function: length of Java = " + length.apply("Java"));
        System.out.println("Supplier: " + supplied);
        System.out.println("BiFunction: " + describeSum.apply(2, 3));
        System.out.println("UnaryOperator: " + addExclamation.apply("Java"));
        System.out.println("BinaryOperator: 4 * 3 = " + multiply.apply(4, 3));

        return isLong.test("Java")
                && !isLong.test("API")
                && length.apply("Java") == 4
                && "Hello from Supplier".equals(supplied)
                && "sum = 5".equals(describeSum.apply(2, 3))
                && "Java!".equals(addExclamation.apply("Java"))
                && multiply.apply(4, 3) == 12
                && consumed.equals(java.util.Collections.singletonList("Java"));
    }
}
