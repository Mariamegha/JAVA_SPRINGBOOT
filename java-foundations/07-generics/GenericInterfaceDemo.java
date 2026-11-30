/**
 * Demonstrates generic interfaces and concrete implementations.
 */
public class GenericInterfaceDemo {
    public interface Repository<T, ID> {
        T findById(ID id);

        T save(T value);
    }

    public static class ApiResponse<T> {
        private final boolean success;
        private final T data;
        private final String error;

        public ApiResponse(boolean success, T data, String error) {
            this.success = success;
            this.data = data;
            this.error = error;
        }

        public boolean isSuccess() {
            return success;
        }

        public T getData() {
            return data;
        }

        public String getError() {
            return error;
        }
    }

    public static class User {
        private final String username;

        public User(String username) {
            this.username = username;
        }

        public String getUsername() {
            return username;
        }
    }

    public static class UserRepository implements Repository<User, Long> {
        private User storedUser;

        @Override
        public User findById(Long id) {
            return id == 101L ? storedUser : null;
        }

        @Override
        public User save(User value) {
            storedUser = value;
            return storedUser;
        }
    }

    public static boolean demonstrate() {
        UserRepository repository = new UserRepository();
        User saved = repository.save(new User("maya"));
        User loaded = repository.findById(101L);
        ApiResponse<User> response = new ApiResponse<>(true, loaded, null);

        return saved != null
                && "maya".equals(response.getData().getUsername())
                && response.isSuccess()
                && response.getError() == null;
    }
}
