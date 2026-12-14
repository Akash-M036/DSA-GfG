class Solution {
    public void dfs(int idx, ArrayList<ArrayList<Integer>> adj, boolean[] vis) {
        vis[idx] = true;
        for (int nei : adj.get(idx)) {
            if (!vis[nei]) {
                dfs(nei, adj, vis);
            }
        }
    }

    int reachableRooms(int n, int[][] gates) {
        n=n+1;
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        ArrayList<ArrayList<Integer>> rev = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
            rev.add(new ArrayList<>());
        }

        for (int[] gate : gates) {
            int u = gate[0];
            int v = gate[1];
            adj.get(u).add(v);
            rev.get(v).add(u);
        }

        boolean[] vis = new boolean[n];
        int last = 0;
        for (int i = 0; i < n; i++) {
            if (!vis[i]) {
                dfs(i, rev, vis);
                last = i;
            }
        }

        Arrays.fill(vis, false);
        dfs(last, rev, vis);
        for (int i = 0; i < n; i++) {
            if (i!=0 && !vis[i]) return 0;
        }

        Arrays.fill(vis, false);
        dfs(last, adj, vis);
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (vis[i]) count++;
        }

        return count;
    }
}



// class Solution {
//     int reachable =-1;
//     int[] dp;
//     public void dfs(int idx, ArrayList<ArrayList<Integer>> adj, boolean[] vis){
//         if(vis[idx]) return;
//         vis[idx] =true;
//         reachable++;
//         dp[idx]+=reachable;
//         for(int nei : adj.get(idx)){
//             dfs(nei, adj, vis);
//         }
//         //vis[idx]=false;
//     }
//     int reachableRooms(int n, int gates[][]) {
//         // code here
//         ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
//         for(int i =0 ; i<= n;i++){
//             adj.add(new ArrayList<>());
//         }
//         for(int i =0; i< gates.length;i++){
//             int u = gates[i][0];
//             int v = gates[i][1];
//             adj.get(u).add(v);
//         }
//         dp = new int[n+1];
//         boolean[] vis = new boolean[n+1];
//         for(int i =0; i<=n;i++){
//             if(!vis[i]){
//                 reachable =-1;
//                 dfs(i,adj,vis);
//             }
//         }
//         System.out.println(Arrays.toString(dp));
//         return 2;
//     }
// }