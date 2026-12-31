class Solution {
    public int secondHighest(String s) {
        int top = -1, runnerUp = -1;
        for (int idx = 0; idx < s.length(); idx++) {
            int val = s.charAt(idx) - '0';
            if (val < 0 || val > 9) continue;
            if (val > top) { runnerUp = top; top = val; }
            else if (val < top && val > runnerUp) runnerUp = val;
        }
        return runnerUp;
    }
}
