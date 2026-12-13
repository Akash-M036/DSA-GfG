class Solution {
    int cnt =0;
    // 3 4 5 6 7 
    int len =0;
    int[] dp;
    boolean loop = false;
    public void dfs(int idx,ArrayList<ArrayList<Integer>> adj,boolean[] vis,int start){
        if(vis[idx]) {
            loop =true;
           // len = dp[idx]
            return;
        }
       // path[idx] =true;
        vis[idx] =true;
        cnt++;
        dp[idx] =cnt;
        for(int nei : adj.get(idx)){
            if(vis[nei]){
                loop =true;
                if(dp[nei]>=start)
                len = Math.max(len,dp[idx]-dp[nei]+1);
            }
            dfs(nei,adj,vis,start);
        }

    }
    public int longestCycle(ArrayList<ArrayList<Integer>> adj) {
        // code here
        dp = new int[adj.size()];
        Arrays.fill(dp,-1);
        boolean[] vis = new boolean[adj.size()];
        int ans =-1;
        for(int i =0; i< adj.size();i++){
            if(!vis[i]){
          //  cnt =0;
            // len=0;
            loop =false;
            dfs(i,adj,vis,cnt+1);
            if(loop)
            ans= Math.max(ans,len);
            }
        }
        return ans==0?-1:ans;
        
    }
}