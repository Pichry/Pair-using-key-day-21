package example;

public class Pair<K, V> {
    private K key;
    private V value;

    public Pair(K key, V value) {
        if (key == null) {
            throw new IllegalArgumentException("we proceed  cannot with  null value");
        }
        this.key = key;
        this.value = value;
    }

    public K getKey() {
        return key;
    }

    public V getValue() {
        return value;
    }

    @Override
    public String toString() {
        return "(Key: " + key + ", Value: " + value + ")";
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) return false;
        if (this == obj) return true;
        if (!(obj instanceof Pair)) return false;

        Pair<?, ?> other = (Pair<?, ?>) obj;

        if (!key.equals(other.key)) return false;
        if (value == null && other.value == null) return true;
        return value != null && value.equals(other.value);
    }

    @Override
    public int hashCode() {
        int result = key.hashCode();
        result = 31 * result + (value != null ? value.hashCode() : 0);
        return result;
    }

    public static <K, V> Pair<K, V> create(K key, V value) {
        return new Pair<>(key, value);
    }
}
