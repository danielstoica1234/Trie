package org.example;

public class TrieA {
    private TrieNodeA root;

    public TrieA() {
        root = new TrieNodeA();
    }

    public void insert(String word) {
        TrieNodeA cur = root;

        for (char c: word.toCharArray()) {
            if (c < 'a' || c> 'z') {
                throw new IllegalArgumentException("Invalid character: ");
            }

            int idx = c - 'a';

            if (cur.getChildren()[idx] == null) {
                TrieNodeA newNode = new TrieNodeA();
                newNode.setSymbol(String.valueOf(c));
                cur.getChildren()[idx] = newNode;
            }

            cur = cur.getChildren()[idx];
        }
        cur.setWord(true);
    }

    public boolean search(String word) {
        TrieNodeA cur = root;

        for (char c : word.toCharArray()) {
            int idx = c - 'a';

            if(cur.getChildren()[idx] == null) {
                return false;
            }

            cur = cur.getChildren()[idx];
        }
        return cur.isWord();
    }

    public boolean startsWith(String prefix) {
        TrieNodeA cur = root;

        for (char c : prefix.toCharArray()) {
            int idx = c - 'a';

            if (cur.getChildren()[idx] == null) {
                return false;
            }

            cur = cur.getChildren()[idx];
        }
        return true;
    }
}
