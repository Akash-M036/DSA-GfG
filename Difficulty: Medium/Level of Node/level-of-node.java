class Solution {
    public int nodeLevel(ArrayList<ArrayList<Integer>> adj, int x) {
        // code here
        Queue<Integer> q = new LinkedList<>();
        q.offer(0);
        int cnt = 0;
        boolean[] vis = new boolean[adj.size()];
        while(!q.isEmpty()){
            int len =q.size();
            for(int i =0; i< len;i++){
            int currnode = q.poll();
            if(currnode == x) return cnt;
            if(vis[currnode]) continue;
            vis[currnode] = true;
            for(int nei : adj.get(currnode)){
                q.offer(nei);
            }
            }
            cnt++;
        }
        return -1;
    }
}