package InterviewQuestions;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

//EPAM
public class SortArrayByFrequency {

    public static void main(String[] args) {
        int[] arr = {4, 5, 6, 5, 4, 3};
//        sortByFrequencyUsingStreams(arr);
        sortByFrequencyWithoutUsingStreams(arr);
    }

/*
    public static void sortByFrequencyUsingStreams(int[] arr) {
        // Step 1: Count the frequency of each element
        Map<Integer, Long> frequencyMap = Arrays.stream(arr)
                .boxed()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        // NOTE: boxed() converts a primitive stream (IntStream, LongStream, or DoubleStream) into a regular object Stream of its wrapper class (Stream<Integer>, Stream<Long>, or Stream<Double>)

        // Step 2: Sort the elements based on frequency and value
        int[] sortedArray = Arrays.stream(arr)
                .boxed()
                .sorted((a, b) -> {
                    long freqA = frequencyMap.get(a);
                    long freqB = frequencyMap.get(b);
                    if (freqA != freqB) {
                        return Long.compare(freqA, freqB); // Sort by frequency in ascending order
                    } else {
                        return Integer.compare(a, b); // Sort by value in ascending order
                    }
                })
                .mapToInt(Integer::intValue)
                .toArray();

        // Print the sorted array
        System.out.println(Arrays.toString(sortedArray));
    }
*/

    public static void sortByFrequencyWithoutUsingStreams(int[] arr) {
        // Step 1: Count the frequency of each element
        Map<Integer, Integer> frequencyMap = new HashMap<>();
        for (int num : arr) {
            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
        }

        // Step 2: Sort the elements based on frequency and value
/*        Arrays.sort(arr, (a, b) -> {
            int freqA = frequencyMap.get(a);
            int freqB = frequencyMap.get(b);
            if (freqA != freqB) {
                return Integer.compare(freqA, freqB); // Sort by frequency in ascending order
            } else {
                return Integer.compare(a, b); // Sort by value in ascending order
            }
        });*/

        Integer[] boxed = Arrays.stream(arr)
                .boxed()
                .toArray(Integer[]::new);

        Arrays.sort(boxed, (a, b) -> {
            int freqA = frequencyMap.get(a);
            int freqB = frequencyMap.get(b);

            if (freqA != freqB) {
                return Integer.compare(freqA, freqB);
            }
            return Integer.compare(a, b);
        });

        for (int i = 0; i < arr.length; i++) {
            arr[i] = boxed[i];
        }

        // Print the sorted array
        System.out.println(Arrays.toString(arr));
    }

}
