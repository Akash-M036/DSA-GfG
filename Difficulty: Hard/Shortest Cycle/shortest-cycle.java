class Solution {
    public int shortCycle(ArrayList<ArrayList<Integer>> adj) {
        int ans = Integer.MAX_VALUE;
        for (int i = 0; i < adj.size(); i++) {
            int[] dp = new int[adj.size()];
            boolean[] vis = new boolean[adj.size()];
            Queue<int[]> q = new LinkedList<>();
            vis[i] = true;
            dp[i] = 1;
            q.add(new int[]{i, -1, 1});

            while (!q.isEmpty()) {
                int[] curr = q.poll();
                int idx = curr[0];
                int par = curr[1];
                int cnt = curr[2];

                for (int nei : adj.get(idx)) {
                    if (!vis[nei]) {
                        vis[nei] = true;
                        dp[nei] = cnt + 1;
                        q.add(new int[]{nei, idx, cnt + 1});
                    } else if (nei != par) {
                        ans = Math.min(ans, cnt + dp[nei] - 1);
                    }
                }
            }
        }
        return ans == Integer.MAX_VALUE ? -1 : ans;
    }
}
