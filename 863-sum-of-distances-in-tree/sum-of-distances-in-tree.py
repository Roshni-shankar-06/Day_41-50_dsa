from collections import defaultdict
from typing import List


class Solution:

  def sumOfDistancesInTree(self, n: int, edges: List[List[int]]) -> List[int]:
    tree = defaultdict(list)
    for u, v in edges:
      tree[u].append(v)
      tree[v].append(u)

    res = [0] * n
    count = [1] * n

    def post_order(node: int, parent: int) -> None:
      for child in tree[node]:
        if child != parent:
          post_order(child, node)
          count[node] += count[child]
          res[node] += res[child] + count[child]

    def pre_order(node: int, parent: int) -> None:
      for child in tree[node]:
        if child != parent:
          res[child] = res[node] - count[child] + (n - count[child])
          pre_order(child, node)

    post_order(0, -1)
    pre_order(0, -1)
    return res