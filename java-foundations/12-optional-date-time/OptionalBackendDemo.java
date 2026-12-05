import java.util.Map;
import java.util.Optional;

public class OptionalBackendDemo {
    private static final Map<Long, User> USERS = Map.of(
            101L, new User(101L, "Maya"),
            102L, new User(102L, "Noah"));

    public static boolean demonstrate() {
        User found = requireUser(101L);
        boolean missingUserHandled = false;
        try {
            requireUser(999L);
        } catch (UserNotFoundException exception) {
            missingUserHandled = "User not found: 999".equals(exception.getMessage());
            System.out.println("Missing user handled: " + exception.getMessage());
        }

        System.out.println("Found user: " + found.id() + " - " + found.name());
        return "Maya".equals(found.name()) && missingUserHandled;
    }

    private static Optional<User> findUserById(long id) {
        return Optional.ofNullable(USERS.get(id));
    }

    private static User requireUser(long id) {
        return findUserById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
    }

    private record User(long id, String name) {
    }

    private static final class UserNotFoundException extends RuntimeException {
        private UserNotFoundException(long id) {
            super("User not found: " + id);
        }
    }
}
