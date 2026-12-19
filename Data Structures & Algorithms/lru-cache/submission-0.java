class LRUCache {

    class Node {
        public int key;
        public int val;
        public Node next;
        public Node prev;

        public Node(int key, int val) {
            this.key = key;
            this.val = val;
        }
    }

    HashMap<Integer, Node> cacheMap;
    final int capacity;

    Node lru;
    Node mru;

    public LRUCache(int capacity) {
        this.cacheMap = new HashMap<>();
        this.capacity = capacity;
        this.lru = null;
        this.mru = null;
    }

    public int get(int key) {
        if (!cacheMap.containsKey(key)) {
            return -1;
        }

        Node node = cacheMap.get(key);

        // This node was just used,
        // so make it MRU.
        moveToMru(node);

        return node.val;
    }

    public void put(int key, int value) {

        // Key already exists
        if (cacheMap.containsKey(key)) {

            Node node = cacheMap.get(key);
            node.val = value;

            moveToMru(node);

            return;
        }

        // Create new node
        Node node = new Node(key, value);

        cacheMap.put(key, node);

        addToMru(node);

        // Capacity exceeded
        if (cacheMap.size() > capacity) {

            Node nodeToRemove = lru;

            remove(nodeToRemove);

            cacheMap.remove(nodeToRemove.key);
        }
    }

    private void addToMru(Node node) {

        // Empty list
        if (mru == null) {
            lru = node;
            mru = node;
            return;
        }

        node.prev = mru;
        node.next = null;

        mru.next = node;

        mru = node;
    }

    private void remove(Node node) {

        // Only node in list
        if (node == lru && node == mru) {
            lru = null;
            mru = null;
            return;
        }

        // Removing LRU
        if (node == lru) {
            lru = node.next;
            lru.prev = null;
            node.next = null;
            return;
        }

        // Removing MRU
        if (node == mru) {
            mru = node.prev;
            mru.next = null;
            node.prev = null;
            return;
        }

        // Removing from middle
        node.prev.next = node.next;
        node.next.prev = node.prev;

        node.prev = null;
        node.next = null;
    }

    private void moveToMru(Node node) {

        // Already MRU
        if (node == mru) {
            return;
        }

        remove(node);
        addToMru(node);
    }
}