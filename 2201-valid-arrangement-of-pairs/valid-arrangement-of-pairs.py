from collections import defaultdict, Counter

class Solution:
    def validArrangement(self, pairs: list[list[int]]) -> list[list[int]]:
        graph = defaultdict(list)
        out_deg = Counter()
        in_deg = Counter()

        for u, v in pairs:
            graph[u].append(v)
            out_deg[u] += 1
            in_deg[v] += 1

        start = pairs[0][0]
        for u in graph:
            if out_deg[u] - in_deg[u] == 1:
                start = u
                break

        ans = []

        def dfs(u: int) -> None:
            while graph[u]:
                v = graph[u].pop()
                dfs(v)
                ans.append([u, v])

        dfs(start)
        return ans[::-1]