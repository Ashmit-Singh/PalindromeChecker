package palindrome;

import java.util.Scanner;

/**
 * Console-based interactive Palindrome Checker application.
 * Presents a menu-driven UI that lets the user choose between
 * five different palindrome-validation strategies.
 */
public class PalindromeChecker {

    // ── ANSI colour codes for pretty output ─────────────────────────────────
    private static final String RESET = "\u001B[0m";
    private static final String GREEN = "\u001B[32m";
    private static final String RED = "\u001B[31m";
    private static final String CYAN = "\u001B[36m";
    private static final String YELLOW = "\u001B[33m";
    private static final String BOLD = "\u001B[1m";
    private static final String PURPLE = "\u001B[35m";

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int choice;

        printBanner();

        do {
            printMenu();
            System.out.print(CYAN + "  ➤ Enter your choice: " + RESET);

            // Guard against non-integer input
            while (!scanner.hasNextInt()) {
                System.out.println(RED + "  ✗ Please enter a valid number (1-6)." + RESET);
                scanner.next();
                System.out.print(CYAN + "  ➤ Enter your choice: " + RESET);
            }
            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1 -> handleSimpleCheck(scanner);
                case 2 -> handleAlphanumericCheck(scanner);
                case 3 -> handleNumericCheck(scanner);
                case 4 -> handleSentenceCheck(scanner);
                case 5 -> handleRecursiveCheck(scanner);
                case 6 -> System.out.println("\n" + GREEN + BOLD
                        + "  ✔ Thank you for using PalindromeChecker. Goodbye!"
                        + RESET + "\n");
                default -> System.out.println(RED + "  ✗ Invalid option. Try again." + RESET);
            }

        } while (choice != 6);

        scanner.close();
    }

    // ── Banner ──────────────────────────────────────────────────────────────

    private static void printBanner() {
        System.out.println();
        System.out.println(PURPLE + BOLD
                + "  ╔══════════════════════════════════════════════════╗");
        System.out.println(
                "  ║           ✦  PALINDROME CHECKER  ✦              ║");
        System.out.println(
                "  ║     Validate strings under different modes       ║");
        System.out.println(
                "  ╚══════════════════════════════════════════════════╝"
                        + RESET);
    }

    // ── Menu ────────────────────────────────────────────────────────────────

    private static void printMenu() {
        System.out.println();
        System.out.println(YELLOW + "  ┌──────────────────────────────────────────┐");
        System.out.println("  │              MAIN MENU                   │");
        System.out.println("  ├──────────────────────────────────────────┤");
        System.out.println("  │  1. Simple Check (ignore case & spaces)  │");
        System.out.println("  │  2. Alphanumeric Only                    │");
        System.out.println("  │  3. Numeric Palindrome                   │");
        System.out.println("  │  4. Sentence Palindrome (Stack-based)    │");
        System.out.println("  │  5. Recursive Check                      │");
        System.out.println("  │  6. Exit                                 │");
        System.out.println("  └──────────────────────────────────────────┘" + RESET);
    }

    // ── Handlers ────────────────────────────────────────────────────────────

    private static void handleSimpleCheck(Scanner sc) {
        System.out.print(CYAN + "  Enter a string: " + RESET);
        String input = sc.nextLine();
        boolean result = PalindromeUtils.isSimplePalindrome(input);
        printResult(input, result, "Simple Check (two-pointer)");
    }

    private static void handleAlphanumericCheck(Scanner sc) {
        System.out.print(CYAN + "  Enter a string: " + RESET);
        String input = sc.nextLine();
        boolean result = PalindromeUtils.isAlphanumericPalindrome(input);
        printResult(input, result, "Alphanumeric Check");
    }

    private static void handleNumericCheck(Scanner sc) {
        System.out.print(CYAN + "  Enter an integer: " + RESET);
        while (!sc.hasNextLong()) {
            System.out.println(RED + "  ✗ Please enter a valid integer." + RESET);
            sc.next();
            System.out.print(CYAN + "  Enter an integer: " + RESET);
        }
        long number = sc.nextLong();
        sc.nextLine(); // consume newline
        boolean result = PalindromeUtils.isNumericPalindrome(number);
        printResult(String.valueOf(number), result, "Numeric Check (math-based)");
    }

    private static void handleSentenceCheck(Scanner sc) {
        System.out.print(CYAN + "  Enter a sentence: " + RESET);
        String input = sc.nextLine();
        boolean result = PalindromeUtils.isSentencePalindrome(input);
        printResult(input, result, "Sentence Check (Stack-based)");
    }

    private static void handleRecursiveCheck(Scanner sc) {
        System.out.print(CYAN + "  Enter a string: " + RESET);
        String input = sc.nextLine();
        boolean result = PalindromeUtils.isRecursivePalindrome(input);
        printResult(input, result, "Recursive Check");
    }

    // ── Result Printer ──────────────────────────────────────────────────────

    private static void printResult(String input, boolean isPalindrome, String mode) {
        System.out.println();
        System.out.println("  ─────────────────────────────────────────");
        System.out.println(BOLD + "  Mode   : " + RESET + mode);
        System.out.println(BOLD + "  Input  : " + RESET + "\"" + input + "\"");
        if (isPalindrome) {
            System.out.println(GREEN + BOLD + "  Result : ✔ Palindrome!" + RESET);
        } else {
            System.out.println(RED + BOLD + "  Result : ✗ Not a Palindrome." + RESET);
        }
        System.out.println("  ─────────────────────────────────────────");
    }
}
