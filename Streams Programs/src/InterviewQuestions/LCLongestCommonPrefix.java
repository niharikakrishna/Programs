package InterviewQuestions;

import java.util.Arrays;

public class LCLongestCommonPrefix {

    // Altimetrik interview - L1
    public static void main(String[] args) {
        String[] strings = {"flower", "flow", "flight"};
        String prefix = strings[0];

        for(int i = 1; i < strings.length; i++) {
            System.out.println("iteration" + i);
            while(!strings[i].startsWith(prefix)) {
                System.out.println("Current prefix: " + prefix);
                prefix = prefix.substring(0, prefix.length() - 1);
            }
        }
        System.out.println("Longest Common Prefix: " + prefix);
    }
}
