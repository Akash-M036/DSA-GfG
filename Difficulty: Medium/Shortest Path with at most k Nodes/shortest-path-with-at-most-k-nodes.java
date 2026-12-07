class Solution {
    int[][] dp;
    public int dfs(int idx,  ArrayList<ArrayList<int[]>> adj , int k,int dest){
        //System.out.println(idx+" "+k);
      //  if(vis[idx]) return Integer.MAX_VALUE;
        if(k<0) return Integer.MAX_VALUE;
        if(idx == dest) return 0;
        if(dp[idx][k]!=-1) return dp[idx][k];
      //  vis[idx] =true;
        int val = Integer.MAX_VALUE;
        for(int[] nei : adj.get(idx)){
            int v1 = nei[0];
            int w1 = nei[1];
            int next = dfs(v1,adj,k-1,dest);
            if(next!= Integer.MAX_VALUE){
                val= Math.min(val,w1+next);
            }
        }
       // vis[idx] =false;
        return dp[idx][k] = val;
    }
    public int findCheapestCost(int V, int[][] edges, int src, int dst, int k) {
        // code here
        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();
        for(int i =0; i< V; i++){
            adj.add(new ArrayList<>());
        }
        dp = new int[V][k+2];
        for(int[] r : dp) Arrays.fill(r,-1);
        for(int i =0;i < edges.length;i++){
            int u = edges[i][0];
            int v = edges[i][1];
            int w = edges[i][2];
            
            adj.get(u).add(new int[]{v,w});
        }
       // boolean[] vis = new boolean[V];
        int ans = dfs(src,adj,k+1, dst);
        return ans == Integer.MAX_VALUE?-1:ans;
    }
}



//  int move =k+1;
//         int[] dist = new int[V];
//         ArrayList<ArrayList<int[]>> adj = new ArrayList<>();
//         for(int i =0; i< V; i++){
//             adj.add(new ArrayList<>());
//         }
//         for(int i =0;i < edges.length;i++){
//             int u = edges[i][0];
//             int v = edges[i][1];
//             int w = edges[i][2];
            
//             adj.get(u).add(new int[]{v,w});
//         }
//         PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->{
//             return a[1]-b[1];
//         });
//         Arrays.fill(dist,Integer.MAX_VALUE);
//         pq.offer(new int[]{src,0,move});
//         dist[src] = 0;
//         while(!pq.isEmpty()){
//             int[] curr = pq.poll();
//             int u1 = curr[0];
//             int cost = curr[1];
//             int nodes = curr[2];
//             if(u1==dst && nodes>=0) return cost;
//             if(u1==dst && nodes<0) return -1;
//             if (cost > dist[u1]) continue;
//             for(int[] nei : adj.get(u1)){
//                 int v1 = nei[0];
//                 int w1 = nei[1];
//                 if(dist[v1]>dist[u1]+w1){
//                     dist[v1]=dist[u1]+w1;
//                     pq.offer(new int[]{v1,cost+w1,nodes-1});
//                 }
//             }
//         }
//         return -1;