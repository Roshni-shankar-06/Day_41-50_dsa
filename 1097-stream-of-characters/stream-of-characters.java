class StreamChecker {
    private static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isWord = false;
    }

    private final TrieNode root = new TrieNode();
    private final StringBuilder stream = new StringBuilder();
    private int maxLen = 0;

    public StreamChecker(String[] words) {
        for (String word : words) {
            maxLen = Math.max(maxLen, word.length());
            TrieNode curr = root;
            // Insert word in reverse order
            for (int i = word.length() - 1; i >= 0; i--) {
                int idx = word.charAt(i) - 'a';
                if (curr.children[idx] == null) {
                    curr.children[idx] = new TrieNode();
                }
                curr = curr.children[idx];
            }
            curr.isWord = true;
        }
    }

    public boolean query(char letter) {
        stream.append(letter);
        // Keep only the last maxLen characters to bound memory
        if (stream.length() > maxLen) {
            stream.deleteCharAt(0);
        }

        TrieNode curr = root;
        // Traverse the stream backward from the newest character
        for (int i = stream.length() - 1; i >= 0; i--) {
            int idx = stream.charAt(i) - 'a';
            curr = curr.children[idx];
            if (curr == null) {
                return false;
            }
            if (curr.isWord) {
                return true;
            }
        }
        return false;
    }
}
