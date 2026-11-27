from math import inf
from typing import List


class Solution:

  def maximumSaleItems(self, items: List[List[int]], budget: int) -> int:
    # dp[j] = max items obtained by buying at most 1 copy of each item type with cost j
    dp = [0] * (budget + 1)
    min_price = inf

    for factor, price in items:
      min_price = min(min_price, price)

      # Buying the first copy gives 1 purchased item + 1 free copy for every j != i
      # where factor divides factor_j (which equals total items divisible by factor)
      gain = sum(1 for factor_j, _ in items if factor_j % factor == 0)

      # Standard 0-1 knapsack transition (iterate backwards)
      for j in range(budget, price - 1, -1):
        dp[j] = max(dp[j], dp[j - price] + gain)

    # Spend any remaining budget (budget - i) on the cheapest item
    return max(items_gained + (budget - i) // min_price for i, items_gained in enumerate(dp))
