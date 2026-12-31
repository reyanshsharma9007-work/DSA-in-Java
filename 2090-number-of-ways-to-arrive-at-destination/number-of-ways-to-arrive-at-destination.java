class Pair {
    long distance;
    int node;

    Pair(long distance, int node) {
        this.distance = distance;
        this.node = node;
    }
}

class Solution {
    public int countPaths(int n, int[][] roads) {

        ArrayList<ArrayList<Pair>> adj = new ArrayList<>();

        for(int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        // Create adjacency list
        for(int[] it : roads) {

            adj.get(it[0]).add(new Pair(it[2], it[1]));
            adj.get(it[1]).add(new Pair(it[2], it[0]));
        }

        PriorityQueue<Pair> pq = new PriorityQueue<>(
            (x, y) -> Long.compare(x.distance, y.distance)
        );

        long[] dist = new long[n];
        int[] ways = new int[n];

        for(int i = 0; i < n; i++) {
            dist[i] = Long.MAX_VALUE;
            ways[i] = 0;
        }

        dist[0] = 0;
        ways[0] = 1;

        pq.add(new Pair(0, 0));

        int mod = (int)1e9 + 7;

        while(!pq.isEmpty()) {

            Pair it = pq.poll();

            long dis = it.distance;
            int node = it.node;

            if(dis > dist[node]) {
                continue;
            }

            for(Pair iter : adj.get(node)) {

                int adjNode = iter.node;
                long edW = iter.distance;

                // Case 1: Shorter distance found
                if(dis + edW < dist[adjNode]) {

                    dist[adjNode] = dis + edW;

                    pq.add(new Pair(dis + edW, adjNode));

                    ways[adjNode] = ways[node];
                }

                // Case 2: Same shortest distance found
                else if(dis + edW == dist[adjNode]) {

                    ways[adjNode] =
                        (ways[adjNode] + ways[node]) % mod;
                }
            }
        }

        return ways[n-1] % mod;
    }
}