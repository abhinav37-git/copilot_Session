class Program {
    public static void main(String[] args) {
        System.out.println("Hello, World!");

        // Test createSubsequence
        String subseq = createSubsequence("abcdef", new int[]{0, 2, 4});
        System.out.println("Subsequence: " + subseq); // Output: ace

        // Test binarySearch
        int[] arr = {1, 3, 5, 7, 9};
        int index = binarySearch(arr, 7);
        System.out.println("Index of 7: " + index); // Output: 3

        // Test isPalindrome
        String text = "madam";
        boolean palindrome = isPalindrome(text);
        System.out.println("Is 'madam' a palindrome? " + palindrome); // Output: true
    }

    // Returns a subsequence of the input string using the provided indices
    public static String createSubsequence(String input, int[] indices) {
        StringBuilder sb = new StringBuilder();
        for (int idx : indices) {
            if (idx >= 0 && idx < input.length()) {
                sb.append(input.charAt(idx));
            }
        }
        return sb.toString();
    }

    // Performs binary search on a sorted array of integers
    public static int binarySearch(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2; // Prevents overflow
            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1; // Target not found
    }

    // Checks whether the given text is a palindrome
    public static boolean isPalindrome(String text) {
        int left = 0;
        int right = text.length() - 1;
        while (left < right) {
            if (text.charAt(left) != text.charAt(right)) {
            return false;
            }
            left++;
            right--;
        }
        return true;
    }

    // Copilot suggestions

    //Context clarity
    //COmment specificity
    //Variable naming
    //Code patterns.

}
