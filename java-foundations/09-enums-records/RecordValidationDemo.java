/**
 * Demonstrates compact canonical constructors for validation and normalization.
 */
public class RecordValidationDemo {
    public record Product(String name, double price) {
        public Product {
            if (name == null || name.isBlank()) {
                throw new IllegalArgumentException("Product name must not be blank");
            }
            if (!Double.isFinite(price) || price <= 0) {
                throw new IllegalArgumentException("Product price must be positive and finite");
            }

            // In a compact constructor, assign to the parameter to change the
            // value that is stored in the implicitly assigned record component.
            name = name.trim();
        }
    }

    public static boolean demonstrate() {
        Product validProduct = new Product("  Notebook  ", 4.50);
        System.out.println("Validated and normalized product: " + validProduct);

        boolean rejectedBlankName = rejectsInvalidProduct("   ", 1.00);
        boolean rejectedNullName = rejectsInvalidProduct(null, 1.00);
        boolean rejectedZeroPrice = rejectsInvalidProduct("Pen", 0.00);
        boolean rejectedInfinitePrice = rejectsInvalidProduct("Pen", Double.POSITIVE_INFINITY);
        System.out.println("Invalid blank/null names and non-positive/non-finite prices were rejected.");

        return "Notebook".equals(validProduct.name())
                && validProduct.price() == 4.50
                && rejectedBlankName
                && rejectedNullName
                && rejectedZeroPrice
                && rejectedInfinitePrice;
    }

    private static boolean rejectsInvalidProduct(String name, double price) {
        try {
            new Product(name, price);
            return false;
        } catch (IllegalArgumentException expected) {
            return true;
        }
    }
}
