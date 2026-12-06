from collections import Counter


class Solution:

  def findSecretWord(self, words: list[str], master: "Master") -> None:
    def matches(a: str, b: str) -> int:
      return sum(c1 == c2 for c1, c2 in zip(a, b))

    candidates = list(words)

    while candidates:
      # Choose the candidate with the smallest worst-case bucket size
      best_word = candidates[0]
      best_worst_case = len(candidates)

      for w1 in candidates:
        buckets = Counter(matches(w1, w2) for w2 in candidates)
        worst_case = max(buckets.values())
        if worst_case < best_worst_case:
          best_worst_case = worst_case
          best_word = w1

      score = master.guess(best_word)
      if score == 6:
        return

      candidates = [w for w in candidates if matches(best_word, w) == score]
