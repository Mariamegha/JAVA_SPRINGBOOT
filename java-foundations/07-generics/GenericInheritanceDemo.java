/**
 * Demonstrates generic inheritance and specialization to a concrete type.
 */
public class GenericInheritanceDemo {
    public static class BaseRepository<T> {
        protected T item;

        public void save(T item) {
            this.item = item;
        }

        public T find() {
            return item;
        }
    }

    public static class StringRepository extends BaseRepository<String> {
        // Inherits methods with String already fixed as the concrete type.
    }

    public static class Account {
        private final String owner;

        public Account(String owner) {
            this.owner = owner;
        }

        public String getOwner() {
            return owner;
        }
    }

    public static class AccountRepository extends BaseRepository<Account> {
    }

    public static boolean demonstrate() {
        StringRepository stringRepository = new StringRepository();
        stringRepository.save("value");

        AccountRepository accountRepository = new AccountRepository();
        accountRepository.save(new Account("Nora"));

        return "value".equals(stringRepository.find())
                && "Nora".equals(accountRepository.find().getOwner());
    }
}
