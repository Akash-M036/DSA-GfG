class Solution {
    public boolean dfs(int idx , ArrayList<ArrayList<Integer>> adj, boolean[] vis, boolean[] path1){
       // System.out.println(idx);
        vis[idx] =true;
        path1[idx]=true;
        for(int nei : adj.get(idx)){
            if(!vis[nei]){
            if(dfs(nei,adj,vis,path1))
                return true;
            }
            if(path1[nei])
                return true;
            
        }
        path1[idx]=false;
        return false;
    }
    public boolean isCyclic(ArrayList<ArrayList<Integer>> adj) {
        // code here
        
        boolean[] vis = new boolean[adj.size()];
        boolean[] path1 = new boolean[adj.size()];
        boolean ans = false;
        for(int i =0; i< adj.size();i++){
            if(!vis[i]){
                ans = ans || dfs(i,adj,vis,path1);
            }
        }
        return ans;
        
    }
}