import java.util.HashSet;
import java.util.Set;

class Solution {
    private static final long MOD1 = 1_000_000_007L;
    private static final long MOD2 = 1_000_000_009L;
    private static final long BASE1 = 31L;
    private static final long BASE2 = 37L;

    public String longestDupSubstring(String s) {
        int n = s.length();
        int left = 1, right = n - 1;
        int bestStart = -1, bestLen = 0;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            int startIdx = search(s, mid);
            if (startIdx != -1) {
                bestStart = startIdx;
                bestLen = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return bestStart == -1 ? "" : s.substring(bestStart, bestStart + bestLen);
    }

    private int search(String s, int len) {
        int n = s.length();
        long hash1 = 0, hash2 = 0;
        long pow1 = 1, pow2 = 1;

        for (int i = 0; i < len; i++) {
            int val = s.charAt(i) - 'a' + 1;
            hash1 = (hash1 * BASE1 + val) % MOD1;
            hash2 = (hash2 * BASE2 + val) % MOD2;
            if (i > 0) {
                pow1 = (pow1 * BASE1) % MOD1;
                pow2 = (pow2 * BASE2) % MOD2;
            }
        }

        Set<Long> seen = new HashSet<>();
        seen.add((hash1 << 32) | hash2);

        for (int i = len; i < n; i++) {
            int outVal = s.charAt(i - len) - 'a' + 1;
            int inVal = s.charAt(i) - 'a' + 1;

            hash1 = ((hash1 - outVal * pow1) % MOD1 + MOD1) % MOD1;
            hash1 = (hash1 * BASE1 + inVal) % MOD1;

            hash2 = ((hash2 - outVal * pow2) % MOD2 + MOD2) % MOD2;
            hash2 = (hash2 * BASE2 + inVal) % MOD2;

            long key = (hash1 << 32) | hash2;
            if (!seen.add(key)) {
                return i - len + 1;
            }
        }

        return -1;
    }
}
