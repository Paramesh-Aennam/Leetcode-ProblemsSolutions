class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] lighted = new int[n+1];
        
        for(int i=0 ; i<n ; i++) {
            if(lights[i] != 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);
                lighted[left]++;
                lighted[right+1]--;
            }
        }

        for(int i=1 ; i<n ; i++) {
            lighted[i] = lighted[i] + lighted[i-1];
        }

        int addnlBulbs = 0;
        int wideLen = 0;
        for(int i=0 ; i<n ; i++) {
            if(lighted[i] == 0) {
                wideLen++;
            } else if(wideLen != 0) {
                addnlBulbs++;
                wideLen = 0;
            }

            if(wideLen == 3) {
                addnlBulbs++;
                wideLen = 0;
            }
        }
        if(wideLen != 0) {
            addnlBulbs++;
        }

        return addnlBulbs;
    }
}