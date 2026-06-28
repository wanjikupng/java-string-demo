/**
 * StringDemo.java
 * Demonstrates that String in Java is IMMUTABLE.
 * Every "modifying" method below actually returns a NEW String object,
 * it never changes the original.
 */
public class StringDemo {
    public static void main(String[] args) {
        String s = "  Hello World  ";

        System.out.println("Original string: \"" + s + "\"");

        // length() - number of characters (includes the spaces here)
        System.out.println("length(): " + s.length());

        // toUpperCase() - returns a new string, all uppercase
        System.out.println("toUpperCase(): " + s.toUpperCase());

        // toLowerCase() - returns a new string, all lowercase
        System.out.println("toLowerCase(): " + s.toLowerCase());

        // indexOf() - position of first occurrence of a substring/char
        System.out.println("indexOf(\"World\"): " + s.indexOf("World"));

        // charAt() - character at a given index
        System.out.println("charAt(2): " + s.charAt(2)); // 'H'

        // trim() - removes leading/trailing whitespace, returns new string
        String trimmed = s.trim();
        System.out.println("trim(): \"" + trimmed + "\"");

        // concat() - joins another string to the end, returns new string
        String concatenated = trimmed.concat(" - Java");
        System.out.println("concat(\" - Java\"): " + concatenated);

        // substring(start, end) - extracts part of the string
        System.out.println("substring(0, 5): " + trimmed.substring(0, 5));

        // split() - breaks the string into an array using a delimiter
        String[] parts = trimmed.split(" ");
        System.out.print("split(\" \") -> [");
        for (int i = 0; i < parts.length; i++) {
            System.out.print(parts[i]);
            if (i < parts.length - 1) System.out.print(", ");
        }
        System.out.println("]");

        // equals() - compares CONTENT (use this, not == which compares references)
        String a = "Java";
        String b = "Java";
        String c = new String("Java");
        System.out.println("a.equals(b): " + a.equals(b)); // true
        System.out.println("a == c: " + (a == c));         // false (different object references)
        System.out.println("a.equals(c): " + a.equals(c)); // true (same content)

        // contains() - checks if a substring exists within the string
        System.out.println("trimmed.contains(\"World\"): " + trimmed.contains("World"));

        // Proof of immutability:
        String original = "immutable";
        String upper = original.toUpperCase();
        System.out.println("\noriginal still: " + original); // unchanged
        System.out.println("upper is a NEW string: " + upper);
    }
}
