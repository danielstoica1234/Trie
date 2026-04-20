package org.example;

public class TrieNodeA {
    private TrieNodeA[] children;
    private boolean isWord;
    private String symbol;

    public TrieNodeA(boolean isWord, String symbol) {
        this.isWord = isWord;
        this.symbol = symbol;
        children = new TrieNodeA[26];
    }

    public TrieNodeA() {
        this.isWord = false;
        this.symbol = null;
        children = new TrieNodeA[26];
    }

    public TrieNodeA[] getChildren() {
        return children;
    }

    public void setChildren(TrieNodeA[] children) {
        this.children = children;
    }

    public boolean isWord() {
        return isWord;
    }

    public void setWord(boolean word) {
        isWord = word;
    }

    public String getSymbol() {
        return symbol;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }
}
