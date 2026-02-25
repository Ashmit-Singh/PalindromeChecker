# 🔁 PalindromeChecker

A **console-based Java application** that validates whether a given string is a palindrome under different conditions, while reinforcing core programming fundamentals and data structure concepts.

---

## ✨ Features

| # | Mode | Description | Concept |
|---|------|-------------|---------|
| 1 | **Simple Check** | Ignores case & spaces | Two-pointer technique |
| 2 | **Alphanumeric Only** | Ignores all non-alphanumeric characters | Character filtering + two pointers |
| 3 | **Numeric Palindrome** | Checks if an integer reads the same reversed | Math (mod / division) |
| 4 | **Sentence Palindrome** | Ignores punctuation, spaces, case | Stack (LIFO comparison) |
| 5 | **Recursive Check** | Classic recursive palindrome test | Recursion fundamentals |

---

## 🚀 Getting Started

### Prerequisites

- **Java 8+** (tested with Java 23)

### Compile

```bash
javac -d out src/palindrome/*.java
```

### Run

```bash
java -cp out palindrome.PalindromeChecker
```

---

## 📸 Example

```
  ╔══════════════════════════════════════════════════╗
  ║           ✦  PALINDROME CHECKER  ✦              ║
  ║     Validate strings under different modes       ║
  ╚══════════════════════════════════════════════════╝

  ┌──────────────────────────────────────────┐
  │              MAIN MENU                   │
  ├──────────────────────────────────────────┤
  │  1. Simple Check (ignore case & spaces)  │
  │  2. Alphanumeric Only                    │
  │  3. Numeric Palindrome                   │
  │  4. Sentence Palindrome (Stack-based)    │
  │  5. Recursive Check                      │
  │  6. Exit                                 │
  └──────────────────────────────────────────┘

  ➤ Enter your choice: 2
  Enter a string: A man, a plan, a canal: Panama

  ─────────────────────────────────────────
  Mode   : Alphanumeric Check
  Input  : "A man, a plan, a canal: Panama"
  Result : ✔ Palindrome!
  ─────────────────────────────────────────
```

---

## 🗂 Project Structure

```
PalindromeChecker/
├── src/
│   └── palindrome/
│       ├── PalindromeChecker.java   # Main class (menu + console UI)
│       └── PalindromeUtils.java     # Core palindrome logic
├── .gitignore
└── README.md
```

---

## 📄 License

This project is released under the [MIT License](https://opensource.org/licenses/MIT).
