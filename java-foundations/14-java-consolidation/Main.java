public class Main {
    public static void main(String[] args) throws ReflectiveOperationException {
        System.out.println("=== Object methods and equality ===");
        ObjectMethodsDemo.run();

        System.out.println("\n=== Student equals and hashCode ===");
        EqualsHashCodeDemo.run();

        System.out.println("\n=== HashSet duplicate prevention ===");
        HashSetDemo.run();

        System.out.println("\n=== String immutability and pool ===");
        StringImmutabilityDemo.run();

        System.out.println("\n=== StringBuilder and StringBuffer ===");
        StringBuilderDemo.run();

        System.out.println("\n=== Runtime custom annotation ===");
        CustomAnnotationDemo.run();

        System.out.println("\n=== Reflection discovery and invocation ===");
        ReflectionDemo.run();

        System.out.println("\nAll Day 14 demonstrations completed successfully.");
    }
}
