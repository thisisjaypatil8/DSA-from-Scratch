import java.util.HashSet;
import java.util.Set;

public class SlidingWindow {
    // 🧠 Find the maximum sum subarray of size K.
    public static int maxSumSubArray(int[] arr, int k){
        int maxSum = 0;
        int windowSum = 0;
        // Calculate the initial window Sum
        for (int i = 0; i < k; i++) {
            windowSum += arr[i];
        }
        maxSum = windowSum;
        // Calculate the current window Sum
        for (int i = k; i < arr.length; i++) {
            windowSum += arr[i] - arr[i-k];
            maxSum = Math.max(maxSum, windowSum);
        }
        return maxSum;

    }
    // 👉 Find the length of the longest substring without repeating characters.
    public static int longestSubstring(String s){
        Set<Character> set = new HashSet<>();
        int start = 0, maxLen = 0;

        for(int end = 0; end < s.length(); end++){
            char rightChar = s.charAt(end);

            // if duplicate found, shrink window
            while (set.contains(rightChar)) {
                set.remove(s.charAt(start));
                start++;
            }

            // expand window
            set.add(rightChar);
            maxLen = Math.max(maxLen, end - start + 1);
        }
        return maxLen;
    }

    

    public static void main(String[] args) {
        // int[] arr = {1, 2, 3, 4, 6, 9};
        // System.out.println("Max sum: " + maxSumSubArray(arr, 3));
        System.out.println("Longest Substring length is: " + longestSubstring("abcabcbb"));

    }
}
