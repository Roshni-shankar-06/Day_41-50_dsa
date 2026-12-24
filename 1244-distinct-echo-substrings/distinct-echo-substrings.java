import java.util.*;

class Solution {
    public int distinctEchoSubstrings(String text) {
        int n = text.length();
        long base = 131L;
        long mod = 1_000_000_007L;

        long[] hash = new long[n + 1];
        long[] pow = new long[n + 1];
        pow[0] = 1;

        for (int i = 0; i < n; i++) {
            hash[i + 1] = (hash[i] * base + text.charAt(i)) % mod;
            pow[i + 1] = (pow[i] * base) % mod;
        }

        Set<Long> seen = new HashSet<>();
        for (int len = 1; len <= n / 2; len++) {
            for (int i = 0; i + 2 * len <= n; i++) {
                long left = getHash(hash, pow, i, i + len, mod);
                long right = getHash(hash, pow, i + len, i + 2 * len, mod);
                if (left == right) {
                    seen.add(left);
                }
            }
        }

        return seen.size();
    }

    private long getHash(long[] hash, long[] pow, int l, int r, long mod) {
        return (hash[r] - (hash[l] * pow[r - l]) % mod + mod) % mod;
    }
}
