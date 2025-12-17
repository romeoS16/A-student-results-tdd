package de.ba.experiment.palindrome;

public class PalindromeChecker {

    /**
     * Prüft, ob ein gegebener String ein Palindrom ist.
     *
     * Ein Palindrom liest sich vorwärts und rückwärts gleich.
     *
     * (Siehe ausführliche Beschreibung in README.md)
     *
     * @param text der zu prüfende Text (kann null sein)
     * @return true, wenn der Text nach vorgegebener Definition ein Palindrom ist, sonst false
     */

    public static boolean isPalindrome(String text) {
        if (text == null) {
            return false;
        }
        String newText = text.toLowerCase().replaceAll(" ", "");

        int length = newText.length();
        for (int i = 0; i < newText.length() - 1; i++) {
            if (newText.charAt(i) != newText.charAt(length - i - 1)) {
                return false;
            }
        }
        return true;
    }
}
