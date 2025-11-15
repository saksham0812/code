import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;


import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

    public class FirstNonRepeatingChar {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter a string: ");
            String str = sc.nextLine();

            // Use LinkedHashMap to preserve insertion order
            Map<Character, Integer> charCount = new LinkedHashMap<>();

            // Count occurrences of each character
            for (char c : str.toCharArray()) {
                charCount.put(c, charCount.getOrDefault(c, 0) + 1);
            }

            // Find the first character with count 1
            for (Map.Entry<Character, Integer> entry : charCount.entrySet()) {
                if (entry.getValue() == 1) {
                    System.out.println("First non-repeating character: " + entry.getKey());
                    return; // Exit after finding the first non-repeating character
                }
            }

            System.out.println("No non-repeating character found.");
        }
    }