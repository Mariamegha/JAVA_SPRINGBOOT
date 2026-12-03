/**
 * Demonstrates a custom functional interface and two ways to implement it.
 */
public class FunctionalInterfaceDemo {
    public static boolean demonstrate() {
        TextFormatter anonymousFormatter = new TextFormatter() {
            @Override
            public String format(String text) {
                return "[" + text.toUpperCase() + "]";
            }
        };

        // A lambda provides the implementation of the interface's one abstract method.
        TextFormatter lambdaFormatter = text -> "[" + text.toUpperCase() + "]";

        String anonymousResult = anonymousFormatter.format("java");
        String lambdaResult = lambdaFormatter.format("java");
        System.out.println("Anonymous class: " + anonymousResult);
        System.out.println("Lambda:          " + lambdaResult);
        return anonymousResult.equals(lambdaResult)
                && "[JAVA]".equals(lambdaResult);
    }
}

/**
 * An interface with exactly one abstract method can be implemented by a lambda.
 */
@FunctionalInterface
interface TextFormatter {
    String format(String text);
}
