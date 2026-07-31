package com.example.kotlinassignment2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.kotlinassignment2.ui.theme.KotlinAssignment2Theme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            KotlinAssignment2Theme {
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    AssignmentScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun AssignmentScreen(
    modifier: Modifier = Modifier
) {
    val encryptedText = caesarCipher(
        text = "Hello World",
        key = 1
    )

    val areAnagrams = areAnagrams(
        firstWord = "dusty",
        secondWord = "study"
    )

    val isSubstring = isSubstringWithoutContains(
        firstString = "Kotlin programming",
        secondString = "program"
    )

    val longest = longestWord(
        sentence = "Kotlin makes Android development enjoyable"
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Text(
            text = "Kotlin Assignment 2",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "Android Development – MWD3B",
            style = MaterialTheme.typography.bodyLarge
        )

        ResultCard(
            title = "Challenge A",
            description = "Encrypt text using a Caesar cipher with key 1",
            result = encryptedText
        )

        ResultCard(
            title = "Challenge B",
            description = "Are \"dusty\" and \"study\" anagrams?",
            result = areAnagrams.toString()
        )

        ResultCard(
            title = "Challenge C",
            description = "Is \"program\" a substring of \"Kotlin programming\"?",
            result = isSubstring.toString()
        )

        ResultCard(
            title = "Challenge D",
            description = "Find the longest word in the sentence",
            result = longest
        )
    }
}

@Composable
fun ResultCard(
    title: String,
    description: String,
    result: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        )
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium
            )

            Text(
                text = "Result: $result",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

/**
 * Challenge A
 *
 * Encrypts a supplied string by shifting each alphabetic character
 * by the specified integer key.
 *
 * The function preserves uppercase and lowercase letters and wraps
 * around the alphabet. For example, with key 1, 'z' becomes 'a'.
 *
 * Non-alphabetic characters are left unchanged.
 *
 * @param text the original text to encrypt
 * @param key the number of alphabet positions to shift
 * @return the encrypted string
 */
fun caesarCipher(
    text: String,
    key: Int
): String {

    val normalizedKey = ((key % 26) + 26) % 26

    return text.map { character ->

        when (character) {

            in 'a'..'z' -> {
                val shifted =
                    (character - 'a' + normalizedKey) % 26

                'a' + shifted
            }

            in 'A'..'Z' -> {
                val shifted =
                    (character - 'A' + normalizedKey) % 26

                'A' + shifted
            }

            else -> character
        }

    }.joinToString("")
}

/**
 * Challenge B
 *
 * Compares two single words and determines whether they are anagrams.
 *
 * Two words are anagrams when they contain exactly the same letters
 * with the same frequency, but possibly in a different order.
 *
 * The comparison is case-insensitive.
 *
 * @param firstWord first word to compare
 * @param secondWord second word to compare
 * @return true if both words are anagrams; otherwise false
 */
fun areAnagrams(
    firstWord: String,
    secondWord: String
): Boolean {

    val firstNormalized = firstWord
        .lowercase()
        .toCharArray()
        .sorted()

    val secondNormalized = secondWord
        .lowercase()
        .toCharArray()
        .sorted()

    return firstNormalized == secondNormalized
}

/**
 * Challenge C
 *
 * Determines whether the second string is a substring of the first
 * string without using String.contains().
 *
 * The function manually compares each possible position in the
 * first string with the characters in the second string.
 *
 * @param firstString the string to search
 * @param secondString the potential substring
 * @return true if secondString occurs inside firstString
 */
fun isSubstringWithoutContains(
    firstString: String,
    secondString: String
): Boolean {

    if (secondString.isEmpty()) {
        return true
    }

    if (secondString.length > firstString.length) {
        return false
    }

    for (startIndex in 0..firstString.length - secondString.length) {

        var matches = true

        for (index in secondString.indices) {

            if (
                firstString[startIndex + index] !=
                secondString[index]
            ) {
                matches = false
                break
            }
        }

        if (matches) {
            return true
        }
    }

    return false
}

/**
 * Challenge D
 *
 * Analyzes a supplied string and returns the longest word.
 *
 * Words are separated using whitespace. Common punctuation marks
 * are removed before comparing word lengths.
 *
 * If multiple words have the same maximum length, the first one
 * encountered is returned.
 *
 * @param sentence the string to analyze
 * @return the longest word, or an empty string if no words exist
 */
fun longestWord(
    sentence: String
): String {

    val words = sentence
        .split(Regex("\\s+"))
        .map { word ->
            word.trim { character ->
                !character.isLetterOrDigit()
            }
        }
        .filter { word ->
            word.isNotEmpty()
        }

    if (words.isEmpty()) {
        return ""
    }

    var longest = words.first()

    for (word in words) {
        if (word.length > longest.length) {
            longest = word
        }
    }

    return longest
}