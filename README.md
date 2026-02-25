# 🔁 PalindromeChecker

A console-based Java application that validates whether a given string is a **palindrome** under multiple conditions — built to strengthen core programming fundamentals and data structure concepts.

---

## 📌 Objective

Design and implement a console application in Java that:
- Checks strings for palindrome validity under **4 different modes**
- Applies key **data structures** (Stack, Deque, arrays) and **algorithms** (two-pointer)
- Provides an **interactive menu** with a built-in demo for quick testing

---

## ✨ Features

| Mode | Description | Approach Used |
|------|-------------|---------------|
| **Strict** | Exact character-by-character match | Two-pointer on `char[]` |
| **Case-Insensitive** | Ignores uppercase/lowercase differences | Two-pointer after `.toLowerCase()` |
| **Alphanumeric** | Ignores spaces, punctuation, and case | Stack-based (push/pop halves) |
| **Sentence (Word-level)** | Checks if words read the same forwards and backwards | Deque (poll from both ends) |

---

## 🗂️ Project Structure

```
PalindromeChecker/
│
├── PalindromeChecker.java   # Main application file (all logic + menu)
└── README.md                # Project documentation
```

---

## 🚀 Getting Started

### Prerequisites
- Java JDK 8 or higher installed
- A terminal / command prompt

### Compile & Run

```bash
# Compile
javac PalindromeChecker.java

# Run
java PalindromeChecker
```

---

## 🖥️ Usage

Once running, you'll see an interactive menu:

```
╔══════════════════════════════════════════════════════════╗
║           P A L I N D R O M E   C H E C K E R           ║
╚══════════════════════════════════════════════════════════╝
────────────────────────────────────────────────────────────
MENU:
  1. Check a string (all modes)
  2. Choose a specific mode
  3. Run built-in demo
  4. Exit
```

### Option 1 — Check a string across all modes
Enter any string and instantly see results for all four palindrome modes.

```
Enter a string: A man, a plan, a canal: Panama

  [Strict]                  → "A man, a plan, a canal: Panama" is NOT a palindrome.
  [Case-Insensitive]        → "A man, a plan, a canal: Panama" is NOT a palindrome.
  [Alphanumeric]            → "A man, a plan, a canal: Panama" is  a palindrome.
  [Sentence (words)]        → "A man, a plan, a canal: Panama" is NOT a palindrome.
```

### Option 2 — Choose a specific mode
Select one mode (a/b/c/d) and test your string against it only.

### Option 3 — Built-in Demo
Runs a curated set of test cases automatically to showcase all modes.

---

## 🧪 Sample Test Cases

| Input | Strict | Case-Insensitive | Alphanumeric | Sentence |
|-------|--------|-----------------|--------------|----------|
| `racecar` | ✅ | ✅ | ✅ | ✅ |
| `RaceCar` | ❌ | ✅ | ✅ | ❌ |
| `A man, a plan, a canal: Panama` | ❌ | ❌ | ✅ | ❌ |
| `No lemon, no melon` | ❌ | ❌ | ✅ | ❌ |
| `Was it a car or a cat I saw` | ❌ | ❌ | ✅ | ❌ |
| `madam I'm Adam` | ❌ | ❌ | ✅ | ❌ |
| `cat ac cat` | ❌ | ❌ | ❌ | ✅ |
| `hello` | ❌ | ❌ | ❌ | ❌ |

---

## 🧠 Concepts & Data Structures

### Two-Pointer Technique
Used in **Strict** and **Case-Insensitive** modes. Places one pointer at the start and one at the end of the character array, moving inward while comparing characters.
- **Time Complexity:** O(n)
- **Space Complexity:** O(1)

### Stack (LIFO)
Used in the **Alphanumeric** mode. The first half of the cleaned string is pushed onto a `Stack<Character>`. Each character of the second half is then compared against a popped element.
- Demonstrates classic stack reversal property
- **Time Complexity:** O(n) | **Space Complexity:** O(n/2)

### Deque (Double-Ended Queue)
Used in the **Sentence (word-level)** mode. Words are loaded into an `ArrayDeque`, then the front and back are polled simultaneously and compared.
- Highlights Deque's bidirectional access advantage
- **Time Complexity:** O(w) where w = word count

### String Manipulation
- `String.toLowerCase()` for case normalization
- `Character.isLetterOrDigit()` for alphanumeric filtering
- `String.split("\\s+")` for word tokenization

---

## 📚 Learning Outcomes

By studying or extending this project, you will practice:
- [x] Array traversal and the two-pointer pattern
- [x] Stack operations (push, pop, isEmpty)
- [x] Deque operations (pollFirst, pollLast, size)
- [x] String processing and character classification
- [x] Writing clean, menu-driven console applications in Java
- [x] Thinking about time and space complexity trade-offs

---

## 🔧 Possible Extensions

- Add **recursive** palindrome checking as a 5th mode
- Support **file input** — check multiple strings from a `.txt` file
- Implement a **GUI** version using Java Swing or JavaFX
- Add **unit tests** with JUnit 5 for all four methods
- Allow **longest palindromic substring** detection

---

## 🤝 Contributing

Contributions, issues, and feature requests are welcome!

1. Fork the repository
2. Create a feature branch: `git checkout -b feature/new-mode`
3. Commit your changes: `git commit -m 'Add recursive mode'`
4. Push to the branch: `git push origin feature/new-mode`
5. Open a Pull Request

---

## 📄 License

This project is open source and available under the [MIT License](LICENSE).

---

## 👤 Author

**Your Name**
- GitHub: [@Ashmit-Singh](https://github.com/Ashmit-Singh)

---

> *"A man, a plan, a canal: Panama"* — the classic palindrome that never gets old. 🛶
