/**
 * Demonstrates several independent generic type parameters.
 */
public class MultipleTypeParametersDemo {
    public static class Pair<K, V> {
        private final K key;
        private final V value;

        public Pair(K key, V value) {
            this.key = key;
            this.value = value;
        }

        public K getKey() {
            return key;
        }

        public V getValue() {
            return value;
        }
    }

    public static boolean demonstrate() {
        Pair<String, Integer> statusCode = new Pair<>("status", 200);
        Pair<Integer, String> row = new Pair<>(7, "Ada");

        Pair<String, Integer> inferred = new Pair<>("retryCount", 3);

        return "status".equals(statusCode.getKey())
                && statusCode.getValue() == 200
                && row.getKey() == 7
                && "Ada".equals(row.getValue())
                && inferred.getValue() == 3;
    }
}
