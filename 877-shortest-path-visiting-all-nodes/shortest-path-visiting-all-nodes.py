from collections import deque


class Solution:

  def shortestPathLength(self, graph: list[list[int]]) -> int:
    n = len(graph)
    if n <= 1:
      return 0

    all_visited = (1 << n) - 1
    queue = deque((node, 1 << node) for node in range(n))
    seen = set((node, 1 << node) for node in range(n))
    steps = 0

    while queue:
      for _ in range(len(queue)):
        node, mask = queue.popleft()
        if mask == all_visited:
          return steps

        for neighbor in graph[node]:
          next_mask = mask | (1 << neighbor)
          if (neighbor, next_mask) not in seen:
            seen.add((neighbor, next_mask))
            queue.append((neighbor, next_mask))

      steps += 1

    return -1
