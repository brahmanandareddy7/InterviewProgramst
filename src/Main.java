import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

public class Main {

    public static Character findFirstNonRepeatedCharacter(String str) {
        if (str == null || str.isEmpty()) {
            return null; // Handle null or empty strings
        }

        Map<Character, Integer> charCountMap = new LinkedHashMap<>();

        // Populate the map with character frequencies
        for (char ch : str.toCharArray()) {
            charCountMap.put(ch, charCountMap.getOrDefault(ch, 0) + 1);
        }

        // Find the first non-repeated character
        for (Map.Entry<Character, Integer> entry : charCountMap.entrySet()) {
            if (entry.getValue() == 1) {
                return entry.getKey();
            }
        }

        return null; // No non-repeated character found
    }

    public static boolean isAnagram(String s, String t) {

        if(s.length() != t.length()) {
            return false;
        }
        char[] sChar=s.toCharArray();
        char[] tChar=t.toCharArray();

        Arrays.sort(sChar);
        Arrays.sort(tChar);
        return Arrays.toString(sChar).equals(Arrays.toString(tChar));


    }

    public static void main(String[] args) {
        String testString1 = "programming";
        String testString2 = "aabbcc";
        String testString3 = "aabccdeeff";
        String testString4 = "";
        System.out.println(isAnagram("anagram","nagaram"));
/*        System.out.println("First non-repeated character in \"" + testString1 + "\": " + findFirstNonRepeatedCharacter(testString1)); // Expected: 'p'
        System.out.println("First non-repeated character in \"" + testString2 + "\": " + findFirstNonRepeatedCharacter(testString2)); // Expected: null
        System.out.println("First non-repeated character in \"" + testString3 + "\": " + findFirstNonRepeatedCharacter(testString3)); // Expected: 'b'
        System.out.println("First non-repeated character in \"" + testString4 + "\": " + findFirstNonRepeatedCharacter(testString4)); // Expected: null
   */ }
}