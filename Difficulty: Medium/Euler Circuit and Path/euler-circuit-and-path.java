class Solution {
    public void dfs(int idx, ArrayList<ArrayList<Integer>> adj, boolean[] vis) {
        vis[idx] = true;
        for (int nei : adj.get(idx)) {
            if (!vis[nei]) {
                dfs(nei, adj, vis);
            }
        }
    }

    public int isEulerCircuit(ArrayList<ArrayList<Integer>> adj) {
        int start = -1;
        for (int i = 0; i < adj.size(); i++) {
            if (adj.get(i).size() > 0) {
                start = i;
                break;
            }
        }
        if (start == -1) return 2;
        boolean[] vis = new boolean[adj.size()];
        dfs(start, adj, vis);

        int odd = 0;
        for (int i = 0; i < adj.size(); i++) {
            if (adj.get(i).size() > 0 && !vis[i]) {
                return 0;
            }
            if (adj.get(i).size() % 2 != 0) {
                odd++;
            }
        }

        if (odd == 0) return 2;
        if (odd == 2) return 1;
        return 0;
    }
}


// class Solution {
//     int edgecount ;
//     HashSet<String> set;
//     public int dfs(int idx, ArrayList<ArrayList<Integer>> adj, int start){
//         edgecount--;
//         if(edgecount==-1 && idx==start) return 2;
//          if(edgecount == -1 && idx!=start) return 1;
//         // if(vis[idx]) return 0;
//         // vis[idx] =true;
//         int ans = 0;
//         for(int nei :adj.get(idx)){
//             String s1 = idx+","+nei;
//             String s2 =nei+","+idx;
//             if(!set.contains(s1) && !set.contains(s2)){
//                 set.add(s1);
//                 set.add(s2);
//                 ans = Math.max(ans,dfs(nei,adj,start));
//             }
          
//         }
//         //ans = Math.max(0,ans);
//         return ans;
//     }
//     public int isEulerCircuit(ArrayList<ArrayList<Integer>> adj) {
//         // code here
//          edgecount =0;
//         for(int i =0; i<adj.size();i++){
//             edgecount = edgecount+ adj.get(i).size();
//         }
//         edgecount/=2;
//         set = new HashSet<>();
//         // boolean[] vis = new boolean[adj.size()];
//         return dfs(0,adj,0);
//     }
// }