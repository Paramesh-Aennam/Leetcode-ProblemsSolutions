class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int mask = 0;
        int[] req = new int[n];
        int[][] dp = new int[n][(int)Math.pow(2, n)];
        List<Integer>[] adj = new ArrayList[n];
        for(int i=0 ; i<n ; i++) {
            adj[i] = new ArrayList<>();
        }

        for(int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            adj[u].add(v);
            req[v] |= (1<<u);
        }

        int maxProfit = 0;
        for(int i=0 ; i<n ; i++) {
            if(req[i] == 0) {
                mask |= (1<<i);
                int profit = dfs(adj, score, dp, req, i, mask, 2) + score[i];
                mask ^= (1<<i);
                maxProfit = Math.max(maxProfit, profit);
                // System.out.println(i+": "+maxProfit);
            }
        }

        return maxProfit;
    }

    private int dfs(List<Integer>[] adj, int[] score, int[][] dp, int[] preReqMask, int node, int mask, int k) {
        // base
        int n = score.length;
        if(mask == Math.pow(2, n) - 1) {
            return 0;
        }

        if(dp[node][mask] != 0) {
            return dp[node][mask];
        }

        int maxPrice = 0;
        for(int i=0 ; i<n ; i++) {
            if(((mask & (1 << i)) == 0) && ((mask&preReqMask[i]) == preReqMask[i])) {
                mask |= (1<<i);
                int price = dfs(adj, score, dp, preReqMask, i, mask, k+1) + score[i]*k;
                mask ^= (1<<i);
                maxPrice = Math.max(price, maxPrice);
                // System.out.println(node+", "+i+": "+price+", "+maxPrice);
            }
        }

        return dp[node][mask] = (maxPrice );
    }
}