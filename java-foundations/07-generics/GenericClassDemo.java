/**
 * Demonstrates a generic class holding one type of value at a time.
 */
public class GenericClassDemo {
    public static class Box<T> {
        private T value;

        public Box(T value) {
            this.value = value;
        }

        public T getValue() {
            return value;
        }

        public void setValue(T value) {
            this.value = value;
        }
    }

    public static class Product {
        private final String name;

        public Product(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }
    }

    public static boolean demonstrate() {
        Box<String> textBox = new Box<>("Hello");
        Box<Integer> numberBox = new Box<>(42);
        Box<Product> productBox = new Box<>(new Product("Laptop"));

        // The compiler knows each box's element type, preventing accidental casts.
        String text = textBox.getValue();
        Integer number = numberBox.getValue();
        String productName = productBox.getValue().getName();

        textBox.setValue("Updated");

        // Diamond operator infers the String type on the right-hand side.
        Box<String> inferredBox = new Box<>("Type inferred");

        return "Updated".equals(textBox.getValue())
                && number == 42
                && "Laptop".equals(productName)
                && "Hello".equals(text)
                && "Type inferred".equals(inferredBox.getValue());
    }
}
