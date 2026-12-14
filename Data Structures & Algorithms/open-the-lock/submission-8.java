class Solution {
    public int openLock(String[] deadends, String target) {
        Set<String> deadlocks = new HashSet<>(Arrays.asList(deadends));
        String start = "0000";
        if(deadlocks.contains(start)) return -1;
        if(start.equals(target)) return 0;
        Set<String> visited = new HashSet<>();
        visited.add(start);

        Queue<String> queue = new LinkedList<>();
        queue.offer(start);

        int turns = 0;

        while(!queue.isEmpty()){
            int size = queue.size();
            turns++;

            for(int i = 0; i < size; i++){
                String curr = queue.poll();

                for(String str : traverse(curr)){

                    if(deadlocks.contains(str)) continue;
                    if(visited.contains(str)) continue;

                    if(str.equals(target)) return turns;

                    queue.offer(str);
                    visited.add(str);
                }
            }
        }
    return -1;
    }

    public List<String> traverse(String curr){
        char [] arr = curr.toCharArray();
        List<String> res = new ArrayList<>();

        for(int i = 0; i < 4; i++){
            char c = arr[i];

            arr[i] = c == '9' ? '0' : (char)(c + 1);
            res.add(new String(arr));
            arr[i] = c == '0' ? '9' : (char)(c - 1);
            res.add(new String(arr));

            arr[i] = c;
        } 

        return res;
    }
}