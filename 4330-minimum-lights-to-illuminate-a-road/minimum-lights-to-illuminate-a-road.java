class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n];
        for (int idx = 0; idx < n; idx++) {
            int power = lights[idx];
            if (power > 0) {
                int left = Math.max(0, idx - power);
                int right = Math.min(n - 1, idx + power);
                diff[left]++;
                if (right + 1 < n) diff[right + 1]--;
            }
        }
        int active = 0, gap = 0, added = 0;
        for (int delta : diff) {
            active += delta;
            if (active == 0) gap++;
            else { added += (gap + 2) / 3; gap = 0; }
        }
        return added + (gap + 2) / 3;
    }
}
