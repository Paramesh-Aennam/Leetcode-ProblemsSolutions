class Solution {
    int n;
    int m;
    public boolean isMatch(String s, String p) {
        m = s.length();
        n = p.length();

        boolean flag = match(s, p, 0, 0);
        return flag;
    }

    private boolean match(String s, String p, int i, int j) {
        if(i == m && j == n) {
            return true;
        } else if (i == m || j == n) {
            if(i == m) {
                return tryToReduce(p, j) == n;
            }
            return false;
        }

        int k = j+1;
        boolean flag = false;
        if(k < n && p.charAt(k) == '*') {
            char ch = p.charAt(j);
            // System.out.println("Star : "+i+", "+j);

            flag = flag || match(s, p, i, k+1);
            while(!flag && i < m && (ch == '.' || s.charAt(i) == ch)) {
                i++;
                flag = flag || match(s, p, i, k+1);
            }
            // System.out.println("end: "+i+", "+k+"\n\n");
            flag = flag || match(s, p, i, k+1);
        } else if(p.charAt(j) == '.') {
            return match(s, p, i+1, j+1);
        } else if(s.charAt(i) == p.charAt(j)) {
            return match(s, p, i+1, j+1);
        }

        return flag;
    }

    private int tryToReduce(String p, int i) {
        // System.out.println("TYUIOp: "+i);
        while(i < n) {
            if(i == n-1) {
                return i;
            } else if (p.charAt(i+1) == '*') {
                i += 2;
            } else {
                return i;
            }
        }
        return i;
    } 
}