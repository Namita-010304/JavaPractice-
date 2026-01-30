package class_practice;
//
//input: "Meet me at the clock tower"
//
//1. first word vowels convert into %
//2. second word consonants convert into #
//3. Third word should be in a CAPITAL
//
//Repeat this sequence from forth word onward
//
//output: "M%%t #e AT th% ##o## TOWER"



public class Stringss {

    // Method to replace vowels with %
    public static String vowelChange(String str) {
        String result = "";

        for (char ch : str.toCharArray()) {
            if (isVowel(ch)) {
                result += "%";
            } else {
                result += ch;
            }
        }
        return result;
    }

    // Method to replace consonants with #
    public static String consonantChange(String str) {
        String result = "";

        for (char ch : str.toCharArray()) {
            if (Character.isLetter(ch) && !isVowel(ch)) {
                result += "#";
            } else {
                result += ch;
            }
        }
        return result;
    }

    // Helper method to check vowel
    public static boolean isVowel(char ch) {
        ch = Character.toLowerCase(ch);
        return ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u';
    }

    public static void main(String[] args) {

        String input = "Meet me at the clock tower";
        String[] words = input.split(" ");

        String output = "";

        for (int i = 0; i < words.length; i++) {

            if (i % 3 == 0) {
                output += vowelChange(words[i]);
            }
            else if (i % 3 == 1) {
                output += consonantChange(words[i]);
            }
            else {
                output += words[i].toUpperCase();
            }

            if (i < words.length - 1) {
                output += " ";
            }
        } 
     
        System.out.println(output);
    }
}
