class Solution {
    public String trafficSignal(int timer) {
        if(timer < 91 && timer > 30) {
            return "Red";
        }
        if(timer == 30) {
            return "Orange";
        }
        if(timer == 0) {
            return "Green";
        }
        return "Invalid";
    }
}