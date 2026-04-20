package org.example;

import java.util.Scanner;

public class Display {
    public static TrieA trieA = new TrieA();
    public static TrieB trieB = new TrieB();

    public static void beginBot() {
        boolean stillPicking = true;
        while (stillPicking) {
            Scanner scan = new Scanner(System.in);
            System.out.println("If using lowercase, press 1. If using mixed, press 2");
            if (scan.nextInt() == 1) {
                int cont = 0;
                while (cont == 0) {
                    System.out.println("Add lowercase word");
                    trieA.insert(scan.next());
                    System.out.println("If no more lowercase words to add, press 1. If continuing, press 0");
                    cont = scan.nextInt();
                }
            }
            if (scan.nextInt() == 2) {
                int cont = 0;
                while (cont == 0) {
                    System.out.println("Add mixed word");
                    trieB.insert(scan.next());
                    System.out.println("If no more mixed words to add, press 1. If continuing, press 0");
                    cont = scan.nextInt();
                }

            }
            boolean stillTheseWords = true;
            while (stillTheseWords) {
                System.out.println(presentMenu());
                System.out.println("Chose an option");
                int userChoice = scan.nextInt();
                switch (userChoice) {
                    case 0:
                        System.out.println("See you later");
                        stillTheseWords = false;
                        stillPicking = false;
                        break;
                    case 1:
                        System.out.println("If word search, choose 1. If prefix search, choose 2. If back to top menu, 3");
                        int choice = scan.nextInt();
                        if (choice == 1) {
                            System.out.println("Choose word to search");
                            String word = scan.next();
                            System.out.println(trieA.search(word));
                        }
                        if (choice == 2) {
                            System.out.println("Choose prefix to search");
                            String prefix = scan.next();
                            System.out.println(trieA.startsWith(prefix));
                        }
                        if (choice == 0) {
                            System.out.println(presentMenu());
                        }
                        break;
                    case 2:
                        System.out.println("If word search, choose 1. If prefix search, choose 2. If back to top menu, 3");
                        int choiceB = scan.nextInt();
                        if (choiceB == 1) {
                            System.out.println("Choose word to search");
                            String word = scan.next();
                            System.out.println(trieB.search(word));
                        }
                        if (choiceB == 2) {
                            System.out.println("Choose prefix to search");
                            String prefix = scan.next();
                            System.out.println(trieB.startsWith(prefix));
                        }
                        if (choiceB == 0) {
                            System.out.println(presentMenu());
                        }
                        break;
                }
            }

        }
    }

    public static String presentMenu() {
        return "+----------------------------------+\n" +
                "¦      Top-Level Menu  \uD83D\uDCEC         ¦\n" +
                "¦----------------------------------¦\n" +
                "¦  1. TrieA                        ¦\n" +
                "¦  2. Trie B                       ¦\n" +
                "¦  0. Exit                         ¦\n" +
                "+----------------------------------+\n" +
                "Choice: ";
    }
}
