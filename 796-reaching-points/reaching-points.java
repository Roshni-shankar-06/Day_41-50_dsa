class Solution {
    public boolean reachingPoints(int sx, int sy, int tx, int ty) {
        // Work backward while both target coordinates exceed the starting coordinates
        while (tx > sx && ty > sy) {
            if (tx > ty) {
                tx %= ty;
            } else {
                ty %= tx;
            }
        }
        
        // Check if one coordinate matches and the other can be reduced in exact steps
        if (tx == sx && ty >= sy) {
            return (ty - sy) % sx == 0;
        }
        if (ty == sy && tx >= sx) {
            return (tx - sx) % sy == 0;
        }
        
        return false;
    }
}
