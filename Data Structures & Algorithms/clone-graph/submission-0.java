/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/


class Solution {
    public Node cloneGraph(Node node) {
        // Base case
        if (node == null) return null;

        HashMap<Node, Node> cloneMap = new HashMap<>();
        Queue<Node> q = new ArrayDeque<>();

        q.offer(node);

        // Create clone of starting node
        cloneMap.put(node, new Node(node.val));

        while (!q.isEmpty()) {

            Node x = q.poll();
            Node xCopy = cloneMap.get(x);

            // Process neighbours
            for (Node n : x.neighbors) {

                // Create clone if it doesn't exist
                if (!cloneMap.containsKey(n)) {
                    cloneMap.put(n, new Node(n.val));
                    q.offer(n);
                }

                // Connect cloned node to cloned neighbour
                xCopy.neighbors.add(cloneMap.get(n));
            }
        }

        return cloneMap.get(node);
    }
}
