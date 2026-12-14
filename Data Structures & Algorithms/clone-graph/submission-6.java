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
        Map<Node, Node> cloneMap = new HashMap<>();

        return createClone(node, cloneMap);
    }

    public Node createClone(Node curr, Map<Node, Node> cloneMap){
        if(cloneMap.containsKey(curr)){
            return cloneMap.get(curr);
        }

        if(curr == null) return null;
        Node clone = new Node(curr.val);
        cloneMap.put(curr, clone);

        for(Node next : curr.neighbors){
            clone.neighbors.add(createClone(next, cloneMap));
        }

        return clone;
    }
}