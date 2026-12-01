from collections import Counter

class Solution:
    def originalDigits(self, s: str) -> str:
        # Count the frequency of every character in the input string
        count = Counter(s)
        
        # Array to store the count of each digit (0-9)
        digits = [0] * 10
        
        # 1. Digits with unique identifying letters
        digits[0] = count['z']  # "zero" is the only word with 'z'
        digits[2] = count['w']  # "two" is the only word with 'w'
        digits[4] = count['u']  # "four" is the only word with 'u'
        digits[6] = count['x']  # "six" is the only word with 'x'
        digits[8] = count['g']  # "eight" is the only word with 'g'
        
        # 2. Digits identified by subtracting overlapping counts
        digits[3] = count['h'] - digits[8]              # 'h' is only in "three" and "eight"
        digits[5] = count['f'] - digits[4]              # 'f' is only in "five" and "four"
        digits[7] = count['s'] - digits[6]              # 's' is only in "seven" and "six"
        
        # 3. Remaining digits
        digits[1] = count['o'] - digits[0] - digits[2] - digits[4]  # 'o' is in "one", "zero", "two", "four"
        digits[9] = count['i'] - digits[5] - digits[6] - digits[8]  # 'i' is in "nine", "five", "six", "eight"
        
        # Build the final string in ascending order
        result = [str(i) * digits[i] for i in range(10)]
        return "".join(result)
