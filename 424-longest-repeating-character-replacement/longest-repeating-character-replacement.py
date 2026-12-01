class Solution:
    def characterReplacement(self, s: str, k: int) -> int:
        count = {}
        left = 0
        max_freq = 0
        max_len = 0

        for right in range(len(s)):
            # Add the current character to the window frequency map
            count[s[right]] = count.get(s[right], 0) + 1
            
            # Track the highest frequency of any single character in the current window
            max_freq = max(max_freq, count[s[right]])

            # If replacements needed > k, shrink the window from the left
            while (right - left + 1) - max_freq > k:
                count[s[left]] -= 1
                left += 1

            # Update the maximum valid window length found so far
            max_len = max(max_len, right - left + 1)

        return max_len
