import heapq
import math


class Solution:
    def mincostToHireWorkers(
        self, quality: list[int], wage: list[int], k: int
    ) -> float:
        ans = math.inf
        quality_sum = 0
        workers = sorted((w / q, q) for q, w in zip(quality, wage))
        max_heap = []

        for ratio, q in workers:
            heapq.heappush(max_heap, -q)
            quality_sum += q

            if len(max_heap) > k:
                quality_sum += heapq.heappop(max_heap)

            if len(max_heap) == k:
                ans = min(ans, quality_sum * ratio)

        return float(ans)