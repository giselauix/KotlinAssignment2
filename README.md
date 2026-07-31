# Kotlin Assignment 2

## Android Development – MWD3B

**Student:** Amalia Binilla  
**Program:** Mobile & Web Development Using AI  
**Institution:** triOS College  
**Language:** Kotlin  
**Development Environment:** Android Studio  
**UI Framework:** Jetpack Compose

---

## Project Overview

Kotlin Assignment 2 demonstrates fundamental Kotlin string-processing
and programming concepts through four coding challenges.

The required Kotlin logic has been integrated into a simple Android
application using Jetpack Compose, allowing the results of each challenge
to be displayed directly in the Android emulator.

---

## Challenges

### Challenge A – String Encryption

Creates a function that accepts a string and an integer key and encrypts
alphabetic characters by shifting them through the alphabet.

The implementation supports alphabet wrap-around.

Example:

```text
Input: Hello World
Key: 1

Output: Ifmmp Xpsme
```

### Challenge B – Anagram Detection

Determines whether two supplied words are anagrams.

Example:

```text
dusty
study

Result: true
```

### Challenge C – Substring Detection

Determines whether a second string occurs inside a first string.

The solution performs the comparison manually and does **not** use
`String.contains()`.

Example:

```text
First String: Kotlin programming
Second String: program

Result: true
```

### Challenge D – Longest Word

Analyzes a supplied sentence and returns its longest word.

Example:

```text
Kotlin makes Android development enjoyable

Result: development
```

---

## Expected Results

| Challenge | Expected Result |
|---|---|
| Challenge A | `Ifmmp Xpsme` |
| Challenge B | `true` |
| Challenge C | `true` |
| Challenge D | `development` |

---

## Kotlin Concepts Demonstrated

This project demonstrates:

- Kotlin functions
- String manipulation
- Character manipulation
- Loops and ranges
- Conditional logic
- Collections
- Function parameters and return values
- Input validation
- Manual substring comparison
- Code documentation
- Kotlin integration with Jetpack Compose

---

## Android Implementation

The assignment logic is implemented as independent Kotlin functions.

Jetpack Compose is used as a presentation layer to display the results
of all four challenges in a simple Android interface.

This keeps the programming logic separate from the user interface while
demonstrating how Kotlin functions can be integrated into an Android
application.

---

## Project Structure

```text
KotlinAssignment2
│
├── app
│   ├── src
│   │   └── main
│   │       ├── java
│   │       │   └── com.example.kotlinassignment2
│   │       │       ├── ui.theme
│   │       │       └── MainActivity.kt
│   │       │
│   │       ├── res
│   │       └── AndroidManifest.xml
│   │
│   └── build.gradle.kts
│
├── gradle
├── build.gradle.kts
├── settings.gradle.kts
└── README.md
```

---

## How to Run

1. Clone or download the repository.
2. Open the project in Android Studio.
3. Allow Gradle synchronization to complete.
4. Select an Android emulator or compatible physical device.
5. Click **Run**.
6. The application will display the results for Challenges A–D.

---

## Testing

The application was tested using an Android emulator.

Verified results:

```text
Challenge A: Ifmmp Xpsme
Challenge B: true
Challenge C: true
Challenge D: development
```

---

## Academic Purpose

This project was created for **Kotlin Assignment 2** in the
**MWD3B Android Development** course.

The purpose of the assignment is to demonstrate understanding of Kotlin
string manipulation, functions, algorithms, loops, conditional logic,
and problem-solving techniques.

---

## Author

**Amalia Bonilla**

Mobile & Web Development Using AI  
triOS College

---

## License

This project is intended for educational purposes.
