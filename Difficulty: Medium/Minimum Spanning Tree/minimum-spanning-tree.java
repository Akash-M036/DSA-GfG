class Solution {
    public int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        // code here
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> {
            return a[1] - b[1];
        });
        pq.offer(new int[]{0, 0});
        int total = 0;
        boolean[] vis = new boolean[adj.size()];
        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int u = curr[0];
            int w = curr[1];
            if (vis[u]) continue;
            vis[u] = true;
            total += w;

            for (ArrayList<Integer> nei : adj.get(u)) {
                int v = nei.get(0);
                int costv = nei.get(1);
                if (!vis[v]) {
                    pq.offer(new int[]{v, costv});
                }
            }
        }
        return total;
    }
}
