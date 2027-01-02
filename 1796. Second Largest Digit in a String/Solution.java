class Solution {
    public int secondHighest(String s) {
        int max1 = -1;
        int max2 = -1;

        for(char ch : s.toCharArray()) {
            int num = ch-'0';
            if(Character.isDigit(ch) && max1 < num) {
                max2 = max1;
                max1 = num;
                // System.out.println(ch+": "+max1+", "+max2);
            } else if(Character.isDigit(ch) && max1 > num && max2 < num) {
                max2 = num;
                // System.out.println(ch+": "+max1+", "+max2);
            }
        }

        return max2;
    }
}