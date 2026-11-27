import java.util.*;

public class Solution {

    public static int longestValidParentheses(String s) {
        int left = 0, right = 0, maxLen = 0;

        // Left to Right traversal
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                left++;
            } else {
                right++;
            }

            if (left == right) {
                maxLen = Math.max(maxLen, 2 * right);
            } else if (right > left) {
                left = 0;
                right = 0;
            }
        }

        left = 0;
        right = 0;

        // Right to Left traversal
        for (int i = s.length() - 1; i >= 0; i--) {
            if (s.charAt(i) == '(') {
                left++;
            } else {
                right++;
            }

            if (left == right) {
                maxLen = Math.max(maxLen, 2 * left);
            } else if (left > right) {
                left = 0;
                right = 0;
            }
        }

        return maxLen;
    }

    public static void main(String[] args) {

        // Example 1
        String s1 = "(()";
        System.out.println("Example 1 Output: " + longestValidParentheses(s1));

        // Example 2
        String s2 = ")()())";
        System.out.println("Example 2 Output: " + longestValidParentheses(s2));

        // Example 3
        String s3 = "";
        System.out.println("Example 3 Output: " + longestValidParentheses(s3));
    }
}
