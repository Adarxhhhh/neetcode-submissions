class Solution {

    List<Integer> courses = new ArrayList<>();
    public int[] findOrder(int n, int[][] req) {
        List<List<Integer>> graph = new ArrayList<>();
        for(int i = 0; i < n; i++){
            graph.add(new ArrayList<>());
        }

        for(int [] r : req){
            graph.get(r[1]).add(r[0]);
        }

        int [] visited = new int[n];

        for(int i = 0; i < n; i++){
            if(visited[i] == 0 && hasCycle(i, graph, visited)) return new int [] {};
        }

        int [] res = new int [n];
        int idx = n - 1;

        for(int course : courses){
            res[idx--] = course;
        }

    return res;
    }

    public boolean hasCycle(int curr, List<List<Integer>> graph, int [] visited){
        visited[curr] = 1;

        for(int next : graph.get(curr)){
            if(visited[next] == 1) return true;
            if(visited[next] == 0 && hasCycle(next, graph, visited)) return true;
        }

        visited[curr] = 2;
        courses.add(curr);
        return false;
    }
}
