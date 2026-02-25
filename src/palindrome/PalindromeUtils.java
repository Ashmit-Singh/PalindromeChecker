package palindrome;

import java.util.Stack;

/**
 * Utility class providing multiple palindrome-checking strategies.
 * Demonstrates two-pointer, stack-based, recursive, and mathematical approaches.
 */
public class PalindromeUtils {

    // ── 1. Simple Check (case-insensitive, ignores spaces) ──────────────────

    /**
     * Checks if the string is a palindrome by ignoring case and spaces.
     * Uses the classic two-pointer technique.
     *
     * @param input the string to check
     * @return true if the input is a simple palindrome
     */
    public static boolean isSimplePalindrome(String input) {
        if (input == null) return false;

        String cleaned = input.replaceAll("\\s+", "").toLowerCase();
        int left = 0;
        int right = cleaned.length() - 1;

        while (left < right) {
            if (cleaned.charAt(left) != cleaned.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    // ── 2. Alphanumeric-Only Check ──────────────────────────────────────────

    /**
     * Checks if the string is a palindrome considering only alphanumeric
     * characters and ignoring case.
     *
     * @param input the string to check
     * @return true if the alphanumeric content forms a palindrome
     */
    public static boolean isAlphanumericPalindrome(String input) {
        if (input == null) return false;

        String cleaned = input.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        int left = 0;
        int right = cleaned.length() - 1;

        while (left < right) {
            if (cleaned.charAt(left) != cleaned.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    // ── 3. Numeric Palindrome (integer) ─────────────────────────────────────

    /**
     * Checks whether a given integer reads the same forwards and backwards.
     * Uses a pure mathematical approach (mod / division) — no string conversion.
     *
     * @param number the integer to check
     * @return true if the number is a numeric palindrome
     */
    public static boolean isNumericPalindrome(long number) {
        if (number < 0) return false;  // negative numbers are not palindromes

        long original = number;
        long reversed = 0;

        while (number > 0) {
            reversed = reversed * 10 + number % 10;
            number /= 10;
        }
        return original == reversed;
    }

    // ── 4. Sentence Palindrome (stack-based) ────────────────────────────────

    /**
     * Checks if a sentence is a palindrome by ignoring punctuation, spaces,
     * and case. Uses a {@link Stack} for LIFO comparison.
     *
     * @param sentence the sentence to check
     * @return true if the sentence is a palindrome
     */
    public static boolean isSentencePalindrome(String sentence) {
        if (sentence == null) return false;

        String cleaned = sentence.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        Stack<Character> stack = new Stack<>();
        for (char c : cleaned.toCharArray()) {
            stack.push(c);
        }

        for (char c : cleaned.toCharArray()) {
            if (c != stack.pop()) {
                return false;
            }
        }
        return true;
    }

    // ── 5. Recursive Check ──────────────────────────────────────────────────

    /**
     * Recursively checks if a string is a palindrome (case-insensitive,
     * ignores spaces).
     *
     * @param input the string to check
     * @return true if the input is a palindrome (recursive approach)
     */
    public static boolean isRecursivePalindrome(String input) {
        if (input == null) return false;
        String cleaned = input.replaceAll("\\s+", "").toLowerCase();
        return recurse(cleaned, 0, cleaned.length() - 1);
    }

    private static boolean recurse(String s, int left, int right) {
        if (left >= right) return true;
        if (s.charAt(left) != s.charAt(right)) return false;
        return recurse(s, left + 1, right - 1);
    }
}
