class Solution {
    public ArrayList<Integer> shortestPath(ArrayList<ArrayList<ArrayList<Integer>>> adj,
                                           int src, int dest) {
        int[] dist = new int[adj.size() + 1];
        int[] parent = new int[adj.size() + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);

        dist[dest] = 0;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> {
            if (a[1] != b[1]) return a[1] - b[1];
            return a[0] - b[0];
        });
        pq.offer(new int[]{dest, 0});

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int u = curr[0];
            int w = curr[1];

            if (u == src) break;
            if (dist[u] < w) continue;

            for (ArrayList<Integer> nei : adj.get(u - 1)) {
                int v = nei.get(0);
                int cost = nei.get(1);

                if (dist[u] + cost < dist[v]) {
                    dist[v] = dist[u] + cost;
                    parent[v] = u;
                    pq.offer(new int[]{v, dist[v]});
                } else if (dist[u] + cost == dist[v] && u < parent[v]) {
                    parent[v] = u;
                }
            }
        }

        if (dist[src] == Integer.MAX_VALUE) {
            return new ArrayList<>(Arrays.asList(-1));
        }

        ArrayList<Integer> ans = new ArrayList<>();
        int curr = src;
        while (curr != -1) {
            ans.add(curr);
            if (curr == dest) break;
            curr = parent[curr];
        }
        return ans;
    }
}
