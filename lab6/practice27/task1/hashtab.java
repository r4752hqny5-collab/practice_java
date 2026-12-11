package practice27.task1;

public class hashtab<K> {
    private Node[] buckets;

    private static class Node {
        private Object key;
        private String value;
        private Node next;

        private Node(Object key, String value, Node next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    public hashtab() {
        hashtabInit();
    }

    public void hashtabInit() {
        buckets = new Node[11];
    }

    public int hashtabHash(K key) {
        if (key == null) {
            throw new IllegalArgumentException("Ключ не может быть null.");
        }
        int index = key.hashCode() % buckets.length;
        if (index < 0) {
            index += buckets.length;
        }
        return index;
    }

    public void hashtabAdd(K key, String value) {
        if (value == null) {
            throw new IllegalArgumentException("Значение не может быть null.");
        }
        int index = hashtabHash(key);
        Node existing = find(buckets[index], key);
        if (existing == null) {
            buckets[index] = new Node(key, value, buckets[index]);
        } else {
            existing.value = value;
        }
    }

    public String hashtabLookup(K key) {
        Node found = find(buckets[hashtabHash(key)], key);
        if (found == null) {
            return null;
        }
        return found.value;
    }

    public String hashtabDelete(K key) {
        int index = hashtabHash(key);
        Node previous = null;
        Node current = buckets[index];
        while (current != null) {
            if (current.key.equals(key)) {
                if (previous == null) {
                    buckets[index] = current.next;
                } else {
                    previous.next = current.next;
                }
                return current.value;
            }
            previous = current;
            current = current.next;
        }
        return null;
    }

    private Node find(Node current, K key) {
        while (current != null) {
            if (current.key.equals(key)) {
                return current;
            }
            current = current.next;
        }
        return null;
    }
}
