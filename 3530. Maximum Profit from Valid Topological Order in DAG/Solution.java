class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] inDeg = new int[n];
        int[] outDeg = new int[n];
        List<Integer>[] inAdj = new ArrayList[n];
        List<Integer>[] outAdj = new ArrayList[n];
        for(int i=0 ; i<n ; i++) {
            inAdj[i] = new ArrayList<>();
            outAdj[i] = new ArrayList<>();
        }

        for(int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            inAdj[u].add(v);
            outAdj[v].add(u);
            inDeg[v]++;
            outDeg[u]++;
        }

        Queue<Integer> nodesOutDeg = new PriorityQueue<>(
            (a, b) -> Integer.compare(score[b], score[a])
        );
        Queue<Integer> nodesInDeg = new PriorityQueue<>(
            (a, b) -> Integer.compare(score[a], score[b])
        );

        for(int i=0 ; i<n ; i++) {
            if(outDeg[i] == 0) {
                nodesOutDeg.add(i);
            }
            if(inDeg[i] == 0) {
                nodesInDeg.add(i);
            }
        }

        // System.out.println(nodes);
        int maxProfit1 = 0;
        int position = n;
        while(!nodesOutDeg.isEmpty()) {
            // System.out.println(nodesOutDeg.peek()+": "+score[nodesOutDeg.peek()]);
            int node = nodesOutDeg.poll();
            maxProfit1 += score[node]*position--;

            for(int neigh : outAdj[node]) {
                outDeg[neigh]--;
                if(outDeg[neigh] == 0) {
                    nodesOutDeg.add(neigh);
                }
            }
        }

        int maxProfit2 = 0;
        position = 1;
        while(!nodesInDeg.isEmpty()) {
            // System.out.println(nodesInDeg.peek()+": "+score[nodesInDeg.peek()]);
            int node = nodesInDeg.poll();
            maxProfit2 += score[node]*position++;

            for(int neigh : inAdj[node]) {
                inDeg[neigh]--;
                if(inDeg[neigh] == 0) {
                    nodesInDeg.add(neigh);
                }
            }
        }

        return Math.max(maxProfit1, maxProfit2);
    }
}