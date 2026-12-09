class Solution {
    int minCycle;
    public void dfs(int idx, int par, int currDist, ArrayList<ArrayList<ArrayList<Integer>>> adj, boolean[] vis, int[] dist) {
            if (currDist >= minCycle) return;

        vis[idx] = true;
        dist[idx] = currDist;

        for (ArrayList<Integer> nei : adj.get(idx)) {
            int nextNode = nei.get(0);
            int weight = nei.get(1);

            if (nextNode == par) continue;

            if (!vis[nextNode]) {
                dfs(nextNode, idx, currDist + weight, adj, vis, dist);
            } 
            else {
                int cycleWeight = (currDist - dist[nextNode]) + weight;
                minCycle = Math.min(minCycle, cycleWeight);
            }
        }
        vis[idx] = false;
    }

    public int findMinCycle(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        int V = adj.size();
        minCycle = Integer.MAX_VALUE;
        boolean[] vis = new boolean[V];
        int[] dist = new int[V];

        for (int i = 0; i < V; i++) {
            dfs(i, -1, 0, adj, vis, dist);
        }

        return minCycle == Integer.MAX_VALUE ? -1 : minCycle;
    }
}


// class Solution {
//     int[][] dp ;
//     public int dfs(int idx,ArrayList<ArrayList<ArrayList<Integer>>> adj,boolean[] vis, int par){
//       //System.out.println(idx);
//         if(dp[idx][par+1]!=-1) return dp[idx][par];
//         if(vis[idx]) return Integer.MAX_VALUE;
//         vis[idx]=true;
//       // path[idx] =true;
//       int pathcost =Integer.MAX_VALUE;
//         for(ArrayList<Integer> nei : adj.get(idx)){
//             if(!vis[nei.get(0)])
//                 pathcost = Math.min(pathcost,nei.get(1)+dfs(nei.get(0),adj,vis,idx));
//             else if(nei.get(0) != par){
//               return pathcost = Math.min(pathcost, nei.get(1));
//                 // return true;
//             }
//         }
//         return dp[idx][par+1] =pathcost;
//         // return false;
//     }
//     public int findMinCycle(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
//         // code here
//         boolean[] vis = new boolean[adj.size()];
//         int ans = Integer.MAX_VALUE;
//         dp = new int[adj.size()][adj.size()+1];
//         for(int[] r : dp)
//         Arrays.fill(r,-1);
//         for(int i =0; i< adj.size();i++){
//             ans = Math.min(ans,dfs(i,adj,vis,-1));
//              // System.out.println("------------------------------");
//             vis = new boolean[adj.size()];
//         }
//         return ans;
//     }
// }