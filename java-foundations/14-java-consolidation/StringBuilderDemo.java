public class StringBuilderDemo {
    public static void run() {
        StringBuilder builder = new StringBuilder("Java");
        builder.append(" Foundations");

        StringBuffer buffer = new StringBuffer("Java");
        buffer.append(" Foundations");

        System.out.println("StringBuilder result: " + builder);
        System.out.println("StringBuffer result: " + buffer);
        System.out.println("Both are mutable character sequences.");
        System.out.println("StringBuffer synchronizes its methods; "
                + "StringBuilder does not.");
    }
}
