from functools import cache

class Solution:
    def canIWin(self, maxChoosableInteger: int, desiredTotal: int) -> bool:
        if desiredTotal <= 0:
            return True
        
        total_sum = maxChoosableInteger * (maxChoosableInteger + 1) // 2
        if total_sum < desiredTotal:
            return False
        if total_sum == desiredTotal:
            return maxChoosableInteger % 2 == 1

        @cache
        def can_win(used_mask: int, remaining: int) -> bool:
            for i in range(maxChoosableInteger):
                bit = 1 << i
                if not (used_mask & bit):
                    # If picking (i + 1) reaches the target, or forces the opponent to lose
                    if i + 1 >= remaining or not can_win(used_mask | bit, remaining - (i + 1)):
                        return True
            return False

        return can_win(0, desiredTotal)
