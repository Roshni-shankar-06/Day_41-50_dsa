class Solution {
    public int nextGreaterElement(int n) {
        char[] digits = String.valueOf(n).toCharArray();
        int i = digits.length - 2;

        // 1. Find the first decreasing digit from the right
        while (i >= 0 && digits[i] >= digits[i + 1]) {
            i--;
        }
        if (i < 0) return -1;

        // 2. Find the smallest digit larger than digits[i] to its right
        int j = digits.length - 1;
        while (digits[j] <= digits[i]) {
            j--;
        }
        swap(digits, i, j);

        // 3. Reverse the suffix after index i
        reverse(digits, i + 1, digits.length - 1);

        // 4. Parse as long to prevent 32-bit integer overflow
        long ans = Long.parseLong(new String(digits));
        return ans > Integer.MAX_VALUE ? -1 : (int) ans;
    }

    private void swap(char[] arr, int i, int j) {
        char temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    private void reverse(char[] arr, int left, int right) {
        while (left < right) {
            swap(arr, left++, right--);
        }
    }
}
