class Solution {
    public int countComponents(int n, int[][] edges) {
        List<List<Integer>> graph = new ArrayList<>();

        for(int i = 0; i < n; i++){
            graph.add(new ArrayList<>());
        }

        for(int [] e : edges){
            graph.get(e[0]).add(e[1]);
            graph.get(e[1]).add(e[0]);
        }

        boolean [] visited = new boolean[n];
        int components = 0;

        for(int i = 0; i < n; i++){
            if(!visited[i]){
                traverse(i, graph, visited);
                components++;
            }
        }
    return components;
    }

    public void traverse(int curr, List<List<Integer>> graph, boolean [] visited){
        visited[curr] = true;

        for(int next : graph.get(curr)){
            if(!visited[next]) traverse(next, graph, visited);
        }
    }
}
