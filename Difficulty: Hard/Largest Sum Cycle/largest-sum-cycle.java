class Solution {
    int ans =-1;
    /*
  3 -  0 - 1 - 2  
    
    
    
    */
   public int dfs(int idx ,ArrayList<ArrayList<Integer>> adj, boolean[] vis,boolean[] path){
      // if(vis[idx]) return;
     // System.out.println(idx);
       vis[idx] = true;
       path[idx]=true;
       int val =-1;
       for(int nei : adj.get(idx)){
           if(!vis[nei]){
              val = Math.max(val,dfs(nei,adj,vis,path));
           }
           if(path[nei]){
               int sum  = nei;
                int last = nei;
                int next = adj.get(last).get(0);
                while(next!=nei){
                    sum = sum+ next;
                    next = adj.get(next).get(0);
                }
                val = Math.max(val,sum);
           }
       }
       path[idx]= false;
       return val;
   }
    public int largestSumCycle(int[] edge) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i =0;i< edge.length; i++){
            adj.add(new ArrayList<>());
        }
        for(int i =0; i< edge.length;i++){
            if(edge[i]!=-1)
            adj.get(i).add(edge[i]);
        }
        boolean[] vis = new boolean[edge.length];
        boolean[] path = new boolean[edge.length];
        for(int i =0; i< edge.length;i++){
            if(!vis[i])
            ans = Math.max(ans, dfs(i,adj,vis,path));
            //  r  = dfs(i,adj,vis,path);
            // System.out.println(r);
        }
        return ans==0 ? -1:ans;
    }
}
