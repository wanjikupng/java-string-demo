/**
 * StringBuilderDemo.java
 * Demonstrates that StringBuilder in Java is MUTABLE.
 * Methods below modify the SAME object directly — no new object is created
 * each time, which makes StringBuilder much more efficient for repeated
 * string edits (e.g. inside loops) compared to String.
 */
public class StringBuilderDemo {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Hello");

        System.out.println("Initial: " + sb);

        // append() - adds text to the end, modifies sb directly
        sb.append(" World");
        System.out.println("after append(\" World\"): " + sb);

        // insert(index, text) - inserts text at a given position
        sb.insert(5, ",");
        System.out.println("after insert(5, \",\"): " + sb);

        // replace(start, end, text) - replaces a range of characters
        sb.replace(0, 5, "Hi");
        System.out.println("after replace(0, 5, \"Hi\"): " + sb);

        // charAt() - character at a given index (read-only, like String's)
        System.out.println("charAt(0): " + sb.charAt(0));

        // setCharAt(index, char) - changes a single character in place
        sb.setCharAt(0, 'h');
        System.out.println("after setCharAt(0, 'h'): " + sb);

        // deleteCharAt(index) - removes a single character
        sb.deleteCharAt(2);
        System.out.println("after deleteCharAt(2): " + sb);

        // delete(start, end) - removes a range of characters
        sb.delete(0, 2);
        System.out.println("after delete(0, 2): " + sb);

        // substring(start, end) - returns a NEW String (does NOT change sb)
        StringBuilder sb2 = new StringBuilder("Programming");
        String sub = sb2.substring(0, 7);
        System.out.println("\nsb2: " + sb2 + " | substring(0,7): " + sub);

        // reverse() - reverses the whole sequence in place
        sb2.reverse();
        System.out.println("after reverse(): " + sb2);

        // toString() - converts the StringBuilder back into a regular String
        String result = sb2.toString();
        System.out.println("toString(): " + result + " (type: " + result.getClass().getSimpleName() + ")");

        // Proof of mutability:
        StringBuilder mutableProof = new StringBuilder("original");
        StringBuilder sameRef = mutableProof; // same object, no copy
        sameRef.append(" - changed");
        System.out.println("\nmutableProof: " + mutableProof); // also changed!
    }
}
