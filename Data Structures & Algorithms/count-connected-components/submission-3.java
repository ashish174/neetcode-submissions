class Solution {
    public int countComponents(int n, int[][] edges) {
        if(n==0 || edges == null || edges.length==0){
            return n;
        }
        //create adjacency list
        Map<Integer, List<Integer>> adjMap = new HashMap<>();
        for(int[] edge : edges){
            int u = edge[0];
            int v = edge[1];
            if(!adjMap.containsKey(u)){
                adjMap.put(u, new ArrayList<>());
            }
            adjMap.get(u).add(v);

            if(!adjMap.containsKey(v)){
                adjMap.put(v, new ArrayList<>());
            }
            adjMap.get(v).add(u);
        }
        int connectedComponentCount = 0;
        Set<Integer> visited = new HashSet<>();
        for(int i=0; i < n; i++){
            if(!visited.contains(i)){
                connectedComponentCount++;
                bfs(i, adjMap, visited);
            }
        }
        return connectedComponentCount;
    }

    void bfs(int start, Map<Integer, List<Integer>> adjMap, Set<Integer> visited){
        Queue<int[]> queue = new LinkedList<>();
        queue.add(new int[] {start, -1});
        visited.add(start);
        while(!queue.isEmpty()){
            int[] queueElem = queue.remove();
            int u = queueElem[0];
            int parentOfU = queueElem[1];
            if(adjMap.containsKey(u)){
                for(int v : adjMap.get(u)){
                    if(!visited.contains(v) && v != parentOfU){
                        queue.add(new int[]{v, u});
                        visited.add(v);
                    }
                }
            }

        }
    }
}
