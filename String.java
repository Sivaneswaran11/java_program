public class String {
    public static void main(String[] args) {
        String str = "Hello, World!";
        String str2 = "    Java Programming    ";
        String str3 = "hello, world!";

        // 1. Length of the string
        System.out.println("Length: " + str.length());

        // 2. Character at a specific index
        System.out.println("Character at index 7: " + str.charAt(7));

        // 3. Substring
        System.out.println("Substring (7 to end): " + str.substring(7));
        System.out.println("Substring (0 to 5): " + str.substring(0, 5));

        // 4. Concatenation
        System.out.println("Concatenation: " + str.concat(" Welcome!"));

        // 5. Index of a character or substring
        System.out.println("Index of 'W': " + str.indexOf('W'));
        System.out.println("Index of 'World': " + str.indexOf("World"));

        // 6. Last index of a character
        System.out.println("Last index of 'o': " + str.lastIndexOf('o'));

        // 7. Equals and EqualsIgnoreCase
        System.out.println("Equals: " + str.equals(str3));
        System.out.println("EqualsIgnoreCase: " + str.equalsIgnoreCase(str3));

        // 8. StartsWith and EndsWith
        System.out.println("Starts with 'Hello': " + str.startsWith("Hello"));
        System.out.println("Ends with 'World!': " + str.endsWith("World!"));

        // 9. Contains
        System.out.println("Contains 'World': " + str.contains("World"));

        // 10. Replace
        System.out.println("Replace 'World' with 'Java': " + str.replace("World", "Java"));

        // 11. To Upper and Lower Case
        System.out.println("To Upper Case: " + str.toUpperCase());
        System.out.println("To Lower Case: " + str.toLowerCase());

        // 12. Trim
        System.out.println("Trimmed: '" + str2.trim() + "'");

        // 13. Split
        String[] words = str.split(", ");
        System.out.println("Split: ");
        for (String word : words) {
            System.out.println(word);
        }

        // 14. IsEmpty and IsBlank
        System.out.println("Is empty: " + str.isEmpty());
        System.out.println("Is blank: " + str2.isBlank());

        // 15. ValueOf
        int number = 42;
        System.out.println("Value of number: " + String.valueOf(number));

        // 16. Format
        String formatted = String.format("Hello %s, your score is %d!", "John", 95);
        System.out.println("Formatted String: " + formatted);

        // 17. Join
        String joined = String.join(", ", "Red", "Green", "Blue");
        System.out.println("Joined String: " + joined);

        // 18. CompareTo and CompareToIgnoreCase
        System.out.println("CompareTo: " + str.compareTo(str3));
        System.out.println("CompareToIgnoreCase: " + str.compareToIgnoreCase(str3));

        // 19. ToCharArray
        char[] charArray = str.toCharArray();
        System.out.println("ToCharArray: ");
        for (char ch : charArray) {
            System.out.print(ch + " ");
        }
        System.out.println();

        // 20. Matches (Regular Expressions)
        System.out.println("Matches '.*World.*': " + str.matches(".*World.*"));
    }
}
