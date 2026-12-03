class Solution {
    public int preimageSizeFZF(int k) {
        // The count of numbers with k trailing zeroes is the difference between
        // the smallest x with at least (k + 1) zeroes and at least k zeroes.
        return (int) (lowerBound(k + 1L) - lowerBound(k));
    }

    // Finds the smallest non-negative integer x such that trailingZeroes(x!) >= target
    private long lowerBound(long target) {
        long left = 0;
        long right = 5L * target;

        while (left < right) {
            long mid = left + (right - left) / 2;
            if (trailingZeroes(mid) >= target) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }

    // Counts trailing zeroes in x! by counting factors of 5
    private long trailingZeroes(long x) {
        long count = 0;
        while (x > 0) {
            x /= 5;
            count += x;
        }
        return count;
    }
}
