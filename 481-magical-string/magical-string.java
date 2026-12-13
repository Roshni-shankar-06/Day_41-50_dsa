class Solution {
    public int magicalString(int n) {
        if (n <= 0) return 0;
        if (n <= 3) return 1;

        int[] s = new int[n + 1];
        s[0] = 1;
        s[1] = 2;
        s[2] = 2;

        int head = 2;      // Reads the group size (1 or 2)
        int tail = 3;      // Writes the next elements
        int num = 1;       // Alternates between 1 and 2
        int onesCount = 1; // Initial "122" already contains one '1'

        while (tail < n) {
            int count = s[head];
            for (int i = 0; i < count; i++) {
                s[tail] = num;
                if (num == 1 && tail < n) {
                    onesCount++;
                }
                tail++;
            }
            num = num ^ 3; // Flips 1 to 2, and 2 to 1
            head++;
        }

        return onesCount;
    }
}
