class Solution {
    int[] down1;
    int[] down2;
    int[] fin;

    public ArrayList<Integer> minHeightRoot(ArrayList<ArrayList<Integer>> adj) {
        down1 = new int[adj.size()];
        down2 = new int[adj.size()];
        fin = new int[adj.size()];

        dfs1(0, -1, adj);
        dfs2(0, -1, 0, adj);

        int ans = Integer.MAX_VALUE;
        for (int i = 0; i < adj.size(); i++) {
            ans = Math.min(ans, fin[i]);
        }

        ArrayList<Integer> arr = new ArrayList<>();
        for (int i = 0; i < adj.size(); i++) {
            if (fin[i] == ans) {
                arr.add(i);
            }
        }
        return arr;
    }

    public int dfs1(int idx, int par, ArrayList<ArrayList<Integer>> adj) {
        for (int nei : adj.get(idx)) {
            if (nei == par) continue;
            int h = 1 + dfs1(nei, idx, adj);
            if (h > down1[idx]) {
                down2[idx] = down1[idx];
                down1[idx] = h;
            } else if (h > down2[idx]) {
                down2[idx] = h;
            }
        }
        return down1[idx];
    }

    public void dfs2(int idx, int par, int up, ArrayList<ArrayList<Integer>> adj) {
        fin[idx] = Math.max(down1[idx], up);

        for (int nei : adj.get(idx)) {
            if (nei == par) continue;
            int use = (down1[idx] == 1 + down1[nei]) ? down2[idx] : down1[idx];
            dfs2(nei, idx, 1 + Math.max(up, use), adj);
        }
    }
}


// class Solution {
//     int ans =Integer.MAX_VALUE;
//     int[] dp ;
//     int[] fin;
//     public int dfs(int idx,ArrayList<ArrayList<Integer>> adj,boolean[] vis){
//         if(vis[idx]) return Integer.MIN_VALUE;
//       // if(dp[idx]!=-1) return dp[idx];
//         vis[idx]=true;
//         int ans1 = 0;
//         for(int nei : adj.get(idx)){
//             ans1 =Math.max(ans1,1+dfs(nei,adj,vis));
//         }
//         return  ans1;
//     }
//     public ArrayList<Integer> minHeightRoot(ArrayList<ArrayList<Integer>> adj) {
//         // Code here
//         dp = new int[adj.size()];
//         Arrays.fill(dp,-1);
//         int[] fin = new int[adj.size()];
//         boolean[] vis = new boolean[adj.size()];
//         for(int i =0; i<adj.size();i++){
//             int x= dfs(i,adj,vis);
//           ans =Math.min(ans, x);
//             fin[i] = x;
//             vis = new boolean[adj.size()];
//         }
//         ArrayList<Integer> arr = new ArrayList<>();
//         for(int i =0; i< adj.size();i++){
//           // System.out.println(dp[i]);
//             if(fin[i]==ans){
//                 arr.add(i);
//             }
//         }
//         return arr;
//     }
// }