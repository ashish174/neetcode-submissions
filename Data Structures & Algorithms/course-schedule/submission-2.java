class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        Map<Integer, List<Integer>> adjMap = new HashMap<>();
        for(int i=0; i<numCourses; i++){
            adjMap.put(i, new ArrayList<>());
        }
        for(int[] edge: prerequisites){
            adjMap.get(edge[0]).add(edge[1]);
        }
        int[] visited = new int[numCourses];
        for(int u=0; u < numCourses; u++){
            if(!canFinishUsingDfs(u, adjMap, visited)){
                return false;
            }
            
        }
        return true;
   
    }

    boolean canFinishUsingDfs(int u, Map<Integer, List<Integer>> adjMap, int[] visited) {
        if(visited[u]==1){
            return false;
        }
        if(visited[u]==2){
            return true;
        }
        //mark visiting
        visited[u] = 1;
        for(int v : adjMap.get(u)){
            if(!canFinishUsingDfs(v, adjMap, visited)){
                return false;
            }
        }
        visited[u] = 2;
        return true;
    }
}
