public class Node {
    int key;
    int val;
    Node prev;
    Node next;

    public Node(int key, int val) {
        this.key = key;
        this.val = val;
        this.prev = null;
        this.next = null;
    }
}



public class LRUCache {

    private HashMap<Integer, Node> cache;
    private int cap;
    private Node left;
    private Node right;

    // hashmap: good lookup speed - O(1)
    // most frequent: keep a doubly linked list where we keep track!
    // left tail: least frequent; right tail: most frequent

    public LRUCache(int capacity) {
        this.cache = new HashMap<>();
        this.cap = capacity;
        this.left = new Node(0, 0);
        this.right = new Node(0, 0);
        this.left.next = this.right;
        this.right.prev = this.left;

    }

    private void remove(Node node) {
        Node prev = node.prev;
        Node nxt = node.next;
        prev.next = nxt;
        nxt.prev = prev;
    }

    private void insert(Node node) { // add to right (most frequent)
        Node prev = this.right.prev;
        prev.next = node;
        node.prev = prev;
        node.next = this.right;
        this.right.prev = node;
    }
    
    public int get(int key) {
        // if key exists return corresponding val
        if (cache.containsKey(key)) {
            Node node = cache.get(key);
            remove(node);
            insert(node);
            return node.val;
        }
        return -1; // else return -1
    }
    
    public void put(int key, int value) {
        // update key's value if key exists
        if (cache.containsKey(key)) {
            remove(cache.get(key));
            Node newnode = new Node(key, value);
            cache.put(key, newnode);
            insert(newnode);
            return;
        }

        if (cache.size() >= cap) {
            Node lru = this.left.next;
            remove(lru);
            cache.remove(lru.key);
        } 
        Node newnode = new Node(key, value);
        cache.put(key, newnode);
        insert(newnode);

    }
}
