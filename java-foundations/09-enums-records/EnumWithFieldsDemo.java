/**
 * Demonstrates enum constants with constructor-initialized fields and methods.
 */
public class EnumWithFieldsDemo {
    public enum SubscriptionPlan {
        BASIC("Entry-level access", 9.99),
        STANDARD("Everyday features", 19.99),
        PREMIUM("All features", 29.99);

        private final String description;
        private final double monthlyPrice;

        // Enum constructors are private (or package-private); callers cannot
        // create additional enum instances with new.
        SubscriptionPlan(String description, double monthlyPrice) {
            this.description = description;
            this.monthlyPrice = monthlyPrice;
        }

        public String getDescription() {
            return description;
        }

        public double getMonthlyPrice() {
            return monthlyPrice;
        }

        public String summary() {
            return name() + ": " + description + " ($" + monthlyPrice + "/month)";
        }
    }

    public static boolean demonstrate() {
        SubscriptionPlan selected = SubscriptionPlan.STANDARD;
        System.out.println(selected.summary());
        System.out.println("Premium monthly price: $"
                + SubscriptionPlan.PREMIUM.getMonthlyPrice());

        return "Everyday features".equals(selected.getDescription())
                && selected.getMonthlyPrice() == 19.99
                && "PREMIUM: All features ($29.99/month)"
                        .equals(SubscriptionPlan.PREMIUM.summary());
    }
}
