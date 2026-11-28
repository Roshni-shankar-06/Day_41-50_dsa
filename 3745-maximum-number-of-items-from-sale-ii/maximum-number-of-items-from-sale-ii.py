from collections import defaultdict
from typing import List


class Solution:

  def maximumSaleItems(self, items: List[List[int]], budget: int) -> int:
    min_price = min(price for _, price in items)
    max_factor = max(factor for factor, _ in items)

    # 1. Count occurrences of each factor
    freq = [0] * (max_factor + 1)
    for factor, _ in items:
      freq[factor] += 1

    # 2. Sieve approach: accumulate counts of all multiples for each factor
    multiples_count = [0] * (max_factor + 1)
    for f in range(1, max_factor + 1):
      if freq[f] == 0:
        continue
      for multiple in range(f, max_factor + 1, f):
        multiples_count[f] += freq[multiple]

    # 3. Group profitable bonus-triggering purchases by price
    # Buying 1 item for `price` to get 1 free item (2 items total) is only
    # better than buying plain cheapest items if `price < 2 * min_price`
    bonus_opportunities = defaultdict(int)
    for factor, price in items:
      if price < 2 * min_price:
        # Subtract 1 to exclude the item itself (i != j)
        free_items = multiples_count[factor] - 1
        if free_items > 0:
          bonus_opportunities[price] += free_items

    # 4. Greedily buy the cheapest bonus-triggering pairs first
    total_items = 0
    for price in sorted(bonus_opportunities):
      pairs = min(bonus_opportunities[price], budget // price)
      total_items += 2 * pairs
      budget -= pairs * price
      if budget < price:
        break

    # 5. Spend any remaining budget on the single cheapest item
    total_items += budget // min_price

    return total_items
