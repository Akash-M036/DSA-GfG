class Solution {
    public boolean dfs(int idx, ArrayList<ArrayList<Integer>> adj,boolean[] vis,int par){
        if(vis[idx]) return false;
        vis[idx] =true;
        for(int nei :adj.get(idx)){
            if(!vis[nei])
                {
                    if(dfs(nei,adj,vis,idx)){
                        return true;
                    }
                }
            else if(nei!=par) return true;
        }
        return false;
    }
    // 0-1-2-3
    public boolean isTree(int V, int[][] edges) {
        // code here
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i =0; i< V;i++){
            adj.add(new ArrayList<>());
        }
        for(int i =0; i< edges.length;i++){
            int u = edges[i][0];
            int v = edges[i][1];
            if(u==v) return false;
            adj.get(u).add(v);
            adj.get(v).add(u);
            // if(adj.get(u).size()>2) return false;
            // if(adj.get(v).size()>2) return false;
        }
        boolean[] vis = new boolean[V];
        boolean ans = dfs(0,adj,vis,-1);
        // System.out.println(ans);
        for(int i =0; i<V;i++){
            if(!vis[i]) return false;
        }
        return !ans;
    }
}