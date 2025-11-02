package z4;

public class Palindrome {
    public static void main(String[] args){
        System.out.println(isPalindromeWord("мадам"));
    }

    public static boolean isPalindromeWord(String str) {
        StringBuilder reverseText = new StringBuilder(str);
        reverseText.reverse();
        return str.equals(reverseText.toString());
    }
}
