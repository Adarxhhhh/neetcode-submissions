class TimeMap {

    class Node{
        String value;
        int timestamp;

        public Node(String value, int timestamp){
            this.value = value;
            this.timestamp = timestamp;
        }
    }

    Map<String, List<Node>> map;

    public TimeMap() {
        map = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        Node newNode = new Node(value, timestamp);
        if(map.containsKey(key)){
            map.get(key).add(newNode);
        }else{
            List<Node> list = new ArrayList<>();
            list.add(newNode);
            map.put(key, list);
        }
    }
    
    public String get(String key, int timestamp) {
        if(!map.containsKey(key)){
            return "";
        }else{
            List<Node> list = map.get(key);
            int l = 0;
            int r = list.size() - 1;
            Node node = new Node("", -1);
            while(l <= r){
                int mid = l + (r - l)/2;
                Node currNode= list.get(mid);

                if(currNode.timestamp <= timestamp){
                    node = currNode;
                    l = mid + 1;
                }else{
                    r = mid - 1;
                }
            }

        return node.value;
        }
    }
}
