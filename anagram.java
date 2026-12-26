import java.util.Arrays;

public class AnagramCheck {
    public static boolean isAnagram(String s1, String s2) {
        // Remove whitespace and convert to lowercase
        s1 = s1.replaceAll("\\s", "").toLowerCase();
        s2 = s2.replaceAll("\\s", "").toLowerCase();

        // Anagrams must have the exact same length
        if (s1.length() != s2.length()) {
            return false;
        }

        // Convert to char arrays and sort
        char[] arr1 = s1.toCharArray();
        char[] arr2 = s2.toCharArray();
        Arrays.sort(arr1);
        Arrays.sort(arr2);

        // Compare sorted arrays
        return Arrays.equals(arr1, arr2);
    }

    public static void main(String[] args) {
        System.out.println(isAnagram("Listen", "Silent"));           // true
        System.out.println(isAnagram("Dormitory", "Dirty room"));   // true
        System.out.println(isAnagram("Hello", "World"));             // false
    }
}
