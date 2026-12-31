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

    private Node[] dict = new Node[101];

    public Node cloneGraph(Node node) {
        if (node == null)
            return null;

        Node newNode = new Node(node.val);
        dict[node.val] = newNode;

        for (Node neighbor : node.neighbors) {
            Node newNodeNeighbor = dict[neighbor.val];
            if (newNodeNeighbor == null) {
                newNodeNeighbor = cloneGraph(neighbor);
            }
            newNode.neighbors.add(newNodeNeighbor);
        }

        return newNode;
    }
    
}