package org.example;

public class TrieB {
    private TrieNodeB root;

    public TrieB() {
        root = new TrieNodeB();
    }

    public void insert(String word) {
        TrieNodeB cur = root;

        for (char c : word.toCharArray()) {
            if (!Character.isLetterOrDigit(c)) {
                throw new IllegalArgumentException("Invalid character: " + c);
            }

            cur.getChildren().putIfAbsent(c, new TrieNodeB());
            cur = cur.getChildren().get(c);
        }

        cur.setEndOfWord(true);
    }

    public boolean search(String word) {
        TrieNodeB cur = root;

        for (char c : word.toCharArray()) {
            if (!cur.getChildren().containsKey(c)) {
                return false;
            }
            cur = cur.getChildren().get(c);
        }
        return cur.isEndOfWord();
    }

    public boolean startsWith(String prefix) {
        TrieNodeB cur = root;

        for (char c : prefix.toCharArray()) {
            if (!cur.getChildren().containsKey(c)) {
                return false;
            }
            cur = cur.getChildren().get(c);
        }
        return true;
    }
}
