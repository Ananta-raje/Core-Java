package com.tcs;

public class ReverseEachWordSentence {

    public static String reverseWord(String s) {

        StringBuilder result = new StringBuilder();

        String[] words = s.trim().split(" ");

        for (int i = 0; i < words.length; i++) {

            StringBuilder word = new StringBuilder(words[i]);

            result.append(word.reverse());

            if (i < words.length - 1) {
                result.append(" ");
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {

        String s = "Java Developer";

        System.out.println(reverseWord(s));
    }
}