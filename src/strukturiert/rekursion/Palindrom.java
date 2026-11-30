package strukturiert.rekursion;

import utils.UserInput;

public class Palindrom {
    private static boolean isPalindrome(String word) {
        word = word.toLowerCase();
        final int HALF_LENGTH = word.length() / 2;
        String firstHalf = word.substring(0, HALF_LENGTH);
        var secondHalf = new StringBuilder(word.substring(word.length() - HALF_LENGTH));
        return firstHalf.contentEquals(secondHalf.reverse());
    }

    private static boolean isPalindromeRecursive(String word) {
        // (I don't see the point of using recursion for this, or most cases.)
        if (word.length() < 2)  return true;

        word = word.toLowerCase();
        final int LAST_INDEX = word.length() - 1;
        final char FIRST_CHAR = word.charAt(0);
        final char LAST_CHAR = word.charAt(LAST_INDEX);
        return FIRST_CHAR == LAST_CHAR
               && isPalindromeRecursive(word.substring(1, LAST_INDEX));
    }

    public static void main() {
        final String WORD = UserInput.readString("Enter a word to check:");

        boolean isPalindrome = isPalindrome(WORD);
        boolean isPalindromeRec = isPalindromeRecursive(WORD);

        System.out.printf("Regular: %s\n", isPalindrome);
        System.out.printf("Recursive: %s\n\n", isPalindromeRec);
    }
}
