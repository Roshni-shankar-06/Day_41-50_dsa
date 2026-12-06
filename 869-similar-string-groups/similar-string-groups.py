class Solution:
    def numSimilarGroups(self, strs: list[str]) -> int:
        n = len(strs)
        visited = [False] * n

        def is_similar(a: str, b: str) -> bool:
            diff = 0
            for char_a, char_b in zip(a, b):
                if char_a != char_b:
                    diff += 1
                    if diff > 2:
                        return False
            return True

        def dfs(index: int) -> None:
            visited[index] = True
            for next_idx in range(n):
                if not visited[next_idx] and is_similar(strs[index], strs[next_idx]):
                    dfs(next_idx)

        groups = 0
        for i in range(n):
            if not visited[i]:
                dfs(i)
                groups += 1

        return groups
