package InterviewQuestions;

import java.util.HashSet;
import java.util.Set;

//Hexaware L1
public class PrintDuplicateElements {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 2, 3, 6, 7, 8, 1};

        Set<Integer> duplicates = new HashSet<>();
        Set<Integer> uniqueElements = new HashSet<>();

//        Without using Streams

        for(int num : arr) {
            if(!uniqueElements.add(num)) {
                duplicates.add(num);
            }
        }

/*        // Using Streams

        Arrays.stream(arr)
                .filter(num -> !uniqueElements.add(num))
                .forEach(duplicates::add);*/

        System.out.println("Duplicate elements in the array: " + duplicates);

    }
}
