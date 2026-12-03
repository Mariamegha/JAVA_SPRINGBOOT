/**
 * Shows common lambda parameter and body forms.
 */
public class LambdaSyntaxDemo {
    public static boolean demonstrate() {
        // Zero parameters require an empty pair of parentheses.
        Runnable noParameters = () -> System.out.println("Zero parameters");

        // Parentheses around one inferred parameter are optional.
        java.util.function.Function<String, Integer> oneParameter =
                text -> text.length();

        // Multiple parameters are enclosed in parentheses.
        java.util.function.BiFunction<Integer, Integer, Integer> expressionBody =
                (left, right) -> left + right;

        // A block body uses braces and an explicit return when producing a value.
        java.util.function.BiFunction<Integer, Integer, Integer> blockBody =
                (left, right) -> {
                    int product = left * right;
                    return product;
                };

        noParameters.run();
        int length = oneParameter.apply("lambda");
        int sum = expressionBody.apply(2, 3);
        int product = blockBody.apply(2, 3);
        System.out.println("One parameter: length = " + length);
        System.out.println("Multiple parameters, expression body: sum = " + sum);
        System.out.println("Multiple parameters, block body: product = " + product);
        return length == 6 && sum == 5 && product == 6;
    }
}
