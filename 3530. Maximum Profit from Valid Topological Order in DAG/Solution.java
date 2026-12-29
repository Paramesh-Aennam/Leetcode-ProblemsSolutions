class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] inDeg = new int[n];
        List<Integer>[] adj = new ArrayList[n];
        for(int i=0 ; i<n ; i++) {
            adj[i] = new ArrayList<>();
        }

        for(int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            adj[u].add(v);
            inDeg[v]++;
        }

        Queue<Integer> nodes = new PriorityQueue<>(
            (a, b) -> Integer.compare(score[a], score[b])
        );
        for(int i=0 ; i<n ; i++) {
            if(inDeg[i] == 0) {
                nodes.add(i);
            }
        }

        // System.out.println(nodes);
        int maxProfit = 0;
        int position = 1;
        while(!nodes.isEmpty()) {
            // System.out.println(nodes.peek()+": "+score[nodes.peek()]);
            int node = nodes.poll();
            maxProfit += score[node]*position++;

            for(int neigh : adj[node]) {
                inDeg[neigh]--;
                if(inDeg[neigh] == 0) {
                    nodes.add(neigh);
                }
            }
        }

        return maxProfit;
    }
}