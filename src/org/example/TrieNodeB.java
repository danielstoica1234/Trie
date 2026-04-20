package org.example;
import java.util.HashMap;
import java.util.Map;

public class TrieNodeB {
    private Map<Character, TrieNodeB> children;
    private boolean isEndOfWord;

    public TrieNodeB() {
        children = new HashMap<>();
        isEndOfWord = false;
    }

    public Map<Character, TrieNodeB> getChildren() {
        return children;
    }

    public void setChildren(Map<Character, TrieNodeB> children) {
        this.children = children;
    }

    public boolean isEndOfWord() {
        return isEndOfWord;
    }

    public void setEndOfWord(boolean endOfWord) {
        isEndOfWord = endOfWord;
    }
}
