/**
 * Demonstrates enum constants, built-in enum methods, type safety, and switch.
 */
public class EnumBasicsDemo {
    public enum OrderStatus {
        NEW,
        PROCESSING,
        SHIPPED,
        DELIVERED
    }

    public static boolean demonstrate() {
        // An enum variable can hold only one of the declared OrderStatus values.
        OrderStatus currentStatus = OrderStatus.PROCESSING;
        System.out.println("Enum variable: " + currentStatus);

        // values() returns the enum constants in declaration order.
        OrderStatus[] statuses = OrderStatus.values();
        System.out.print("values(): ");
        for (OrderStatus status : statuses) {
            System.out.print(status + " ");
        }
        System.out.println();

        // valueOf() converts the exact constant name or throws an exception.
        OrderStatus parsedStatus = OrderStatus.valueOf("SHIPPED");
        String enumName = parsedStatus.name();
        int ordinal = parsedStatus.ordinal();
        System.out.println("valueOf(\"SHIPPED\").name(): " + enumName);
        System.out.println("SHIPPED ordinal: " + ordinal);

        String statusText = "SHIPPED";
        boolean stringMatches = statusText.equals("SHIPPED");
        System.out.println("String comparison needs matching text: " + stringMatches);
        System.out.println("Enums restrict values to declared constants and let the compiler "
                + "catch incompatible enum types.");

        String description;
        switch (currentStatus) {
            case NEW:
                description = "Order received";
                break;
            case PROCESSING:
                description = "Order is being prepared";
                break;
            case SHIPPED:
                description = "Order is on its way";
                break;
            case DELIVERED:
                description = "Order arrived";
                break;
            default:
                throw new AssertionError("Unhandled order status");
        }
        System.out.println("Switch description: " + description);

        return statuses.length == 4
                && statuses[0] == OrderStatus.NEW
                && parsedStatus == OrderStatus.SHIPPED
                && "SHIPPED".equals(enumName)
                && ordinal == 2
                && stringMatches
                && "Order is being prepared".equals(description);
    }
}
