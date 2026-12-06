import heapq

class Solution:
    def minRefuelStops(self, target: int, startFuel: int, stations: list[list[int]]) -> int:
        max_heap = []  # stores negative fuel to simulate a max-heap
        reach = startFuel
        stops = 0
        i = 0
        n = len(stations)

        while reach < target:
            while i < n and stations[i][0] <= reach:
                heapq.heappush(max_heap, -stations[i][1])
                i += 1

            if not max_heap:
                return -1

            reach += -heapq.heappop(max_heap)
            stops += 1

        return stops
  