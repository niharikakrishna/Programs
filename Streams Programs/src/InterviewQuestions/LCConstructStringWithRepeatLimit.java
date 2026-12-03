package InterviewQuestions;

//Mphasis AI interview - L1
public class LCConstructStringWithRepeatLimit {

    public static void main(String[] args) {
        String s = "cczazcc";
        int repeatLimit = 3;
        String result = constructStringWithRepeatLimit(s, repeatLimit);
        System.out.println("Constructed string: " + result);
    }


    public static String constructStringWithRepeatLimit(String s, int repeatLimit) {

        int[] freq = new int[26]; // Create an array to store the frequency of each character (a-z)

        for (char ch : s.toCharArray()) { // Iterate through every character in the input string
            freq[ch - 'a']++; // Convert character into an array index and increment its frequency
        }

        StringBuilder result = new StringBuilder(); // Create StringBuilder to construct the final string efficiently

        for (int i = 25; i >= 0; i--) { // Traverse from z to a to get the lexicographically largest string

            if (freq[i] == 0) { // Check whether the current character is available
                continue; // Skip the character if its frequency is zero
            }

            int count = Math.min(freq[i], repeatLimit); // Find how many times the current character can be appended

            for (int j = 0; j < count; j++) { // Repeat the loop 'count' times
                result.append((char) (i + 'a')); // Convert the array index back to a character and append it
            }

            freq[i] -= count; // Reduce the frequency by the number of characters already appended

            if (freq[i] > 0) { // Check whether any occurrences of the current character are still remaining

                int j = i - 1; // Start searching from the next smaller character

                while (j >= 0 && freq[j] == 0) { // Continue searching while the character is unavailable
                    j--; // Move to the next smaller character
                }

                if (j < 0) { // Check whether any smaller character is available to break the repetition
                    break; // Stop because we cannot append the remaining characters without violating the limit
                }

                result.append((char) (j + 'a')); // Append one smaller character as a separator
                freq[j]--; // Reduce its frequency because we have used one occurrence

                i++; // Increment i so the outer loop's i-- brings us back to the current character
            }
        }

        return result.toString(); // Convert StringBuilder into String and return the final result
    }
}
