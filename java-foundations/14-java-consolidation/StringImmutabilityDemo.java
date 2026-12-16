public class StringImmutabilityDemo {
    public static void run() {
        String original = "Java";
        String unchanged = original.concat(" Foundations");
        System.out.println("After concat without assignment: " + original);
        System.out.println("New value returned by concat: " + unchanged);

        String literal = "Java";
        String anotherLiteral = "Java";
        String constructed = new String("Java");
        String interned = constructed.intern();

        System.out.println("Two identical literals share a reference: "
                + (literal == anotherLiteral));
        System.out.println("Literal and new String share a reference: "
                + (literal == constructed));
        System.out.println("Literal and new String have equal contents: "
                + literal.equals(constructed));
        System.out.println("intern() returns the pooled reference: "
                + (literal == interned));
    }
}
