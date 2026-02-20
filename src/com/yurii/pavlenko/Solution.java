package com.yurii.pavlenko;

/**
 * Performs complex text editing using deletion and replacement.
 */
public class Solution {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("I love Java!");

        // Remove the word "love" and the following space
        // Index 2 is 'l', index 7 is the position after the space
        sb.delete(2, 7);

        // At this point sb is "I Java!"
        // Now replace "Java" with "am programmer"
        // "Java" now starts at index 2 and ends before the exclamation mark at index 6
        sb.replace(2, 6, "am programmer");

        // Output the final result with explicit conversion
        System.out.println("Updated phrase: " + sb.toString());
    }
}