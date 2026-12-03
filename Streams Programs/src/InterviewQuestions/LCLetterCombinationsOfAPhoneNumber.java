package InterviewQuestions;

import java.util.ArrayList;
import java.util.List;

//IBS Software interview - L1
public class LCLetterCombinationsOfAPhoneNumber {

    public static void main(String[] args) {
        String digits = "23";
        System.out.println(letterCombinations(digits));
    }

    public static List<String> letterCombinations(String digits) {

        List<String> result = new ArrayList<>();
        if(digits == null || digits.isEmpty()) {
            return result; // Return an empty list if the input is null or empty
        }

        String[] mapping = {
                "",
                "",
                "abc",
                "def",
                "ghi",
                "jkl",
                "mno",
                "pqrs",
                "tuv",
                "wxyz"
        };

        backtrack(digits, 0, new StringBuilder(), result, mapping);
        return result;
    }

    private static void backtrack(String digits, int index, StringBuilder current, List<String> result, String[] mapping) {
        if(index == digits.length()) {
            result.add(current.toString());
            return;
        }

        int digit = digits.charAt(index) - '0';
        String letters = mapping[digit];
        for(char c : letters.toCharArray()) {
            current.append(c);
            backtrack(digits, index + 1, current, result, mapping);
            current.deleteCharAt(current.length() - 1);
        }
    }
}

