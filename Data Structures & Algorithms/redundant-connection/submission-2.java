class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        if(edges==null|| edges.length==0){
            return new int[0];
        }
        int numOfVertices = edges.length;
        //vertices start from 1
        int[] parent = new int[numOfVertices+1];
        
        for(int u=1; u < parent.length; u++){
            parent[u] = u;
        }
        for(int[] edge : edges){
            int root1 = findRoot(edge[0], parent);
            int root2 = findRoot(edge[1], parent);
            if(root1==root2){
                return edge;
            } else{
                union(root1, root2, parent);
            }
        }
        return new int[0];
    }

    private int findRoot(int u, int[] parent){
        while(u != parent[u]){
            //point to grandparent
            parent[u] = parent[parent[u]];
            u = parent[u];
        }
        return u;
    }

    private void union(int root1, int root2, int[] parent){
        parent[root1]= root2;
    } 



}
