import java.util.Scanner;

public class CODES2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        System.out.print("Enter a String : ");
        String str1 = sc.nextLine();
        System.out.println("The string after changing the case is " + changeCase(str1));

        // ii) Reverse string
        System.out.println("The string after reversing is " + reverse(str1));

        // iii) Compare two strings
        System.out.print("Enter the second string for comparision : ");
        String str2 = sc.nextLine();
        System.out.println("The difference between ASCII value is " + asciiDifference(str1, str2));

        // iv) Insert one string into another
        System.out.print("Enter the string to be inserted into first string : ");
        String str3 = sc.nextLine();
        System.out.println("The string after insertion is : " + str1 + " " + str3);

        // v) Uppercase and Lowercase
        System.out.print("Enter a String : ");
        String str4 = sc.nextLine();
        System.out.println("Uppercase: " + str4.toUpperCase());
        System.out.println("Lowercase: " + str4.toLowerCase());

        // vi) Check character position
        System.out.print("Enter a String : ");
        String str5 = sc.nextLine();
        System.out.print("Enter a character : ");
        char ch = sc.next().charAt(0);

        int pos = str5.indexOf(ch);
        if (pos != -1 )
            System.out.println("Position of entered character: " + pos);
        else
            System.out.println("Entered character is not present");

        sc.nextLine(); // clear buffer

        // vii) Palindrome check
        System.out.print("Enter a String : ");
        String str6 = sc.nextLine();
        if (str6.equals(reverse(str6)))
            System.out.println("Entered string is palindrome");
        else
            System.out.println("Entered string is not a palindrome");

        // viii) Word, vowel and consonant count
        System.out.print("Enter a String : ");
        String str7 = sc.nextLine();
        countWordsVowelsConsonants(str7);

        sc.close();
    }

    static String changeCase(String str) {
        String result = "";
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (Character.isLowerCase(c))
                result += Character.toUpperCase(c);
            else
                result += Character.toLowerCase(c);
        }
        return result;
    }

    static String reverse(String str) {
        String rev = "";
        for (int i = str.length() - 1; i >= 0; i--)
            rev += str.charAt(i);
        return rev;
    }

    static int asciiDifference(String s1, String s2) {
        int sum1 = 0, sum2 = 0;
        for (int i = 0; i < s1.length(); i++)
            sum1 += s1.charAt(i);
        for (int i = 0; i < s2.length(); i++)
            sum2 += s2.charAt(i);
        return Math.abs(sum1 - sum2);
    }

    static void countWordsVowelsConsonants(String str) {
        int words = str.trim().split("\\s+").length;
        int vowels = 0, consonants = 0;

        str = str.toLowerCase();

        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (c >= 'a' && c <= 'z') {
                if ("aeiou".indexOf(c) != -1)
                    vowels++;
                else
                    consonants++;
            }
        }

        System.out.println("No. of words: " + words);
        System.out.println("No. of vowels: " + vowels);
        System.out.println("No. of consonants: " + consonants);
    }
}