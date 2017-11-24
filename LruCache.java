import java.util.HashMap;
import java.util.Map;
import java.util.OptionalInt;

public final class LruCache {
    private static final class Node {
        final int key;
        int value;
        Node previous;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private final int capacity;
    private final Map<Integer, Node> entries = new HashMap<>();
    private final Node head = new Node(0, 0);
    private final Node tail = new Node(0, 0);

    public LruCache(int capacity) {
        if (capacity < 0) throw new IllegalArgumentException("Capacity must be nonnegative");
        this.capacity = capacity;
        head.next = tail;
        tail.previous = head;
    }

    public OptionalInt get(int key) {
        Node node = entries.get(key);
        if (node == null) return OptionalInt.empty();
        unlink(node);
        addFirst(node);
        return OptionalInt.of(node.value);
    }

    public void put(int key, int value) {
        if (capacity == 0) return;
        Node node = entries.get(key);
        if (node == null) {
            if (entries.size() == capacity) {
                Node oldest = tail.previous;
                unlink(oldest);
                entries.remove(oldest.key);
            }
            node = new Node(key, value);
            entries.put(key, node);
        } else {
            unlink(node);
            node.value = value;
        }
        addFirst(node);
    }

    private static void unlink(Node node) {
        node.previous.next = node.next;
        node.next.previous = node.previous;
    }

    private void addFirst(Node node) {
        node.previous = head;
        node.next = head.next;
        head.next.previous = node;
        head.next = node;
    }

    public static void main(String[] args) {
        LruCache cache = new LruCache(2);
        cache.put(1, 10);
        cache.put(2, 20);
        System.out.println(cache.get(1).getAsInt());
        cache.put(3, 30);
        System.out.println(cache.get(2).isPresent());
        System.out.println(cache.get(3).getAsInt());
    }
}
