class Solution {
    public HashSet<Integer> dfs(int node, ArrayList<ArrayList<Integer>> revAdj, ArrayList<HashSet<Integer>> dp) {
        if (!dp.get(node).isEmpty()) return dp.get(node);

        HashSet<Integer> arr = new HashSet<>();
        for (int parent : revAdj.get(node)) {
            arr.addAll(dfs(parent, revAdj, dp));
        }
        arr.add(node); // Marks node as visited/computed even if it has 0 ancestors
        dp.set(node, arr);
        return arr;
    }

    public ArrayList<ArrayList<Integer>> findAncestors(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();
        ArrayList<ArrayList<Integer>> revAdj = new ArrayList<>();
        ArrayList<HashSet<Integer>> dp = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            revAdj.add(new ArrayList<>());
            dp.add(new HashSet<>());
        }

        // Reverse edges: u -> v becomes v -> u
        for (int u = 0; u < V; u++) {
            for (int v : adj.get(u)) {
                revAdj.get(v).add(u);
            }
        }

        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            HashSet<Integer> nums = dfs(i, revAdj, dp);
            ArrayList<Integer> tmp = new ArrayList<>();
            for (int x : nums) {
                if (x != i) { // Exclude self without mutating cached dp[i]
                    tmp.add(x);
                }
            }
            Collections.sort(tmp);
            ans.add(tmp);
        }

        return ans;
    }
}


// class Solution {
//   ArrayList<HashSet<Integer>> set;
//     public void dfs(int idx,ArrayList<ArrayList<Integer>> adj,ArrayList<ArrayList<Integer>> ans,boolean[] vis){
//         //System.out.println(idx);
//         if(vis[idx]) return;
//         vis[idx] = true;
//     //    set.add(idx);
//         for(int nei : adj.get(idx)){
//             if(!vis[nei]){
//               for(int x : ans.get(idx)){
//                   if(!set.get(nei).contains(x)){
//                       set.get(nei).add(x);
//                       ans.get(nei).add(x);
//                   }
//               }
//                 if (!set.get(nei).contains(idx)) {
//                  set.get(nei).add(idx);
//               ans.get(nei).add(idx);
//                 }
//                 dfs(nei,adj,ans,vis);
//             }
//         }
//     }
//     public ArrayList<ArrayList<Integer>> findAncestors(
//         ArrayList<ArrayList<Integer>> adj) {
//         // Code here
//         ArrayList<ArrayList<Integer>> ans  = new ArrayList<>();
//              set = new ArrayList<>();
//         for(int i =0; i< adj.size();i++){
//             ans.add(new ArrayList<>());
//             set.add(new HashSet<>());
//         }
//         boolean[] vis = new boolean[adj.size()];
             
//         for(int i =0; i< adj.size();i++){
//             if(!vis[i]){
//                 dfs(i,adj,ans,vis);
//             }
//             vis = new boolean[adj.size()];
//             }
//         for(int i =0; i< adj.size();i++){
//             Collections.sort(ans.get(i));
//         }
//         return ans;
        
//     }
// }