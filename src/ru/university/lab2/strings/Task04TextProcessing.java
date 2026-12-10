package ru.university.lab2.strings;

public class Task04TextProcessing {

    public void run() {
        System.out.println("Задание 4 Обработка текста ");
        testPalindrome();
        testReverseWords();
        testCountChars();
        testCaesar();
        testLongestWord();
        System.out.println();
    }

    private void testPalindrome() {
        String s1 = "А роза упала на лапу Азора!";
        String s2 = "Привет мир";
        System.out.println("1 Палиндром");
        System.out.println("   \"" + s1 + "\" -> " + isPalindrome(s1));
        System.out.println("   \"" + s2 + "\" -> " + isPalindrome(s2));
    }

    private boolean isPalindrome(String text) {
        char[] chars = text.toLowerCase().toCharArray();
        // Сначала соберём только буквы и цифры в новый массив
        char[] clean = new char[chars.length];
        int len = 0;
        for (int i = 0; i < chars.length; i++) {
            if (Character.isLetterOrDigit(chars[i])) {
                clean[len] = chars[i];
                len++;
            }
        }
        // Теперь проверяем симметричность с двух концов
        for (int i = 0; i < len / 2; i++) {
            if (clean[i] != clean[len - 1 - i]) {
                return false;
            }
        }
        return true;
    }

    private void testReverseWords() {
        String text = "кот съел мышь";
        System.out.println("2 Разворот слов: \"" + text + "\" -> \"" + reverseWords(text) + "\"");
    }

    private String reverseWords(String text) {
        String[] words = text.split(" ");
        String result = "";
        for (int i = words.length - 1; i >= 0; i--) {
            result = result + words[i];
            if (i > 0) {
                result = result + " ";
            }
        }
        return result;
    }

    private void testCountChars() {
        String text = "Hello 123 Привет";
        countCategories(text);
    }

    private void countCategories(String text) {
        int vowels = 0;
        int consonants = 0;
        int digits = 0;
        int spaces = 0;

        String allVowels = "aeiouyаеёиоуыэюя";
        char[] chars = text.toLowerCase().toCharArray();

        for (int i = 0; i < chars.length; i++) {
            char c = chars[i];
            if (c == ' ') {
                spaces++;
            } else if (Character.isDigit(c)) {
                digits++;
            } else if (Character.isLetter(c)) {
                if (allVowels.indexOf(c) != -1) {
                    vowels++;
                } else {
                    consonants++;
                }
            }
        }
        System.out.println("3 В строке \"" + text + "\": гласных = " + vowels
                + ", согласных = " + consonants + ", цифр = " + digits + ", пробелов = " + spaces);
    }

    private void testCaesar() {
        String msg = "Hello Java 25!";
        int k = 3;
        String enc = encryptCaesar(msg, k);
        String dec = decryptCaesar(enc, k);
        System.out.println("4. Шифр Цезаря (k = " + k + "):");
        System.out.println("   Было        " + msg);
        System.out.println("   Зашифровано " + enc);
        System.out.println("   Расшифровано" + dec);
    }

    private String encryptCaesar(String text, int k) {
        char[] chars = text.toCharArray();
        int shift = k % 26;
        for (int i = 0; i < chars.length; i++) {
            char c = chars[i];
            if (c >= 'A' && c <= 'Z') {
                c = (char) (c + shift);
                if (c > 'Z') {
                    c = (char) (c - 26);
                }
                if (c < 'A') {
                    c = (char) (c + 26);
                }
                chars[i] = c;
            } else if (c >= 'a' && c <= 'z') {
                c = (char) (c + shift);
                if (c > 'z') {
                    c = (char) (c - 26);
                }
                if (c < 'a') {
                    c = (char) (c + 26);
                }
                chars[i] = c;
            }
        }
        return new String(chars);
    }

    private String decryptCaesar(String text, int k) {
        return encryptCaesar(text, -k);
    }

    private void testLongestWord() {
        String text = "Программирование на языке Java очень интересное";
        System.out.println("5 Самое длинное слово \"" + findLongestWord(text) + "\"");
    }

    private String findLongestWord(String text) {
        String[] words = text.split(" ");
        String longest = "";
        for (int i = 0; i < words.length; i++) {
            if (words[i].length() > longest.length()) {
                longest = words[i];
            }
        }
        return longest;
    }
}
