class pair {
    int first;
    int second;

    pair(int first, int second) {
        this.first = first;
        this.second = second;
    }
}

class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {

        int[] dist = new int[n+1];
        Arrays.fill(dist, (int)1e9);

        dist[k] = 0;

        PriorityQueue<pair> pq = new PriorityQueue<>(
            (a,b) -> a.second - b.second
        );

        pq.add(new pair(k,0));

        while(!pq.isEmpty()) {

            pair p = pq.poll();

            int source = p.first;
            int time = p.second;

            if(time > dist[source]) continue;

            for(int[] it : times) {

                if(it[0] == source) {

                    int adj = it[1];
                    int adjTime = it[2];

                    if(time + adjTime < dist[adj]) {

                        dist[adj] = time + adjTime;

                        pq.add(new pair(adj, dist[adj]));
                    }
                }
            }
        }

        int delay = 0;

        for(int i=1; i<=n; i++) {

            if(dist[i] == (int)1e9) return -1;

            delay = Math.max(delay, dist[i]);
        }

        return delay;
    }
}