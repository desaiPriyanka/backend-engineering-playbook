package com.priyanka.assignments.basics;
/* Basic Caesar Cipher implementation 
* base is the alphabet where each letter is shifted by a fixed number of 
* positions (ideally its a:A)
* shift is the number of positions to shift each letter (say 3)
* for decrypting, we shift in the opposite direction so shift = 26 - shift
*/
public class BasicCaesarCipher {
    public static String encrypt(String text, int shift) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (Character.isLetter(ch)) {
                char base = Character.isLowerCase(ch) ? 'a' : 'A';
                ch = (char) ((ch - base + shift) % 26 + base);
            }
            result.append(ch);
        }
        return result.toString();
    }

    public static String decrypt(String text, int shift) {
        return encrypt(text, 26 - shift);
    }

    public static void main(String[] args) {
        String originalText = "Hello, World!";
        int shift = 3;

        String encryptedText = encrypt(originalText, shift);
        System.out.println("Encrypted Text: " + encryptedText);

        String decryptedText = decrypt(encryptedText, shift);
        System.out.println("Decrypted Text: " + decryptedText);
    }
    
}
