class TimeMap {

    class Node{
        String value;
        int time;

        public Node(String value, int time){
            this.value = value;
            this.time = time;
        }
    }

    Map<String, List<Node>> kvStore;

    public TimeMap() {
        kvStore = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        Node node = new Node(value, timestamp);
        if(kvStore.containsKey(key)){
            kvStore.get(key).add(node);
        }else{
            List<Node> list = new ArrayList<>();
            list.add(node);
            kvStore.put(key, list);
        }
    }
    
    public String get(String key, int timestamp) {
        if(!kvStore.containsKey(key)) return "";
        else{
            List<Node> list = kvStore.get(key);
            if(list.size() == 0) return "";

            int l = 0;
            int r = list.size() - 1;
            int ans = -1;

            while(l <= r){
                int mid = l + (r - l)/2;
                Node node = list.get(mid);
                if(node.time == timestamp){
                    return node.value;
                }
                else if(node.time < timestamp){
                    ans = mid;
                    l = mid + 1;
                }else{
                    r = mid - 1;
                }
            }
        return ans == -1 ? "" : list.get(ans).value;
        }
    }
}
