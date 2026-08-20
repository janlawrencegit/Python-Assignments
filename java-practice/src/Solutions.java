import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Solutions {

    public static void fizzBuzz(int n) {
        for (int i = 1; i <= n; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.println("FizzBuzz");
            } else if (i % 3 == 0) {
                System.out.println("Fizz");
            } else if (i % 5 == 0) {
                System.out.println("Buzz");
            } else {
                System.out.println(i);
            }
        }
    }

    public static int countDroppedRequests(List<Integer> server) {
        int threads = 0;
        int dropped = 0;
        for (int event : server) {
            if (event == -1) {
                if (threads > 0) {
                    threads--;
                } else {
                    dropped++;
                }
            } else {
                threads += event;
            }
        }
        return dropped;
    }

    public static int uniformSubstring(String s) {
        int maxLen = 1;
        int currentLen = 1;
        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) == s.charAt(i - 1)) {
                currentLen++;
            } else {
                currentLen = 1;
            }
            maxLen = Math.max(maxLen, currentLen);
        }
        return maxLen;
    }

    public static Map<String, Integer> rebalancePortfolio(
            Map<String, Integer> current,
            Map<String, Integer> target) {
        Map<String, Integer> adjustments = new HashMap<>();
        for (String asset : current.keySet()) {
            adjustments.put(asset, target.get(asset) - current.get(asset));
        }
        return adjustments;
    }

    public static int secondLargest(int[] nums) {
        int largest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        for (int n : nums) {
            if (n > largest) {
                second = largest;
                largest = n;
            } else if (n > second && n != largest) {
                second = n;
            }
        }
        if (second == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Need at least 2 distinct values");
        }
        return second;
    }

    public static boolean isValidParentheses(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            } else {
                if (stack.isEmpty()) {
                    return false;
                }
                char open = stack.pop();
                if (open == '(' && c != ')') return false;
                if (open == '[' && c != ']') return false;
                if (open == '{' && c != '}') return false;
            }
        }
        return stack.isEmpty();
    }

    public static int countWords(String s) {
        if (s == null || s.isBlank()) {
            return 0;
        }
        return s.trim().split("\\s+").length;
    }

    public static String reverseWords(String sentence) {
        if (sentence == null || sentence.isBlank()) {
            return "";
        }
        String[] parts = sentence.trim().split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (int i = parts.length - 1; i >= 0; i--) {
            if (sb.length() > 0) {
                sb.append(' ');
            }
            sb.append(parts[i]);
        }
        return sb.toString();
    }

    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int need = target - nums[i];
            if (seen.containsKey(need)) {
                return new int[] { seen.get(need), i };
            }
            seen.put(nums[i], i);
        }
        return null;
    }

    public static int[] mergeSorted(int[] a, int[] b) {
        int[] result = new int[a.length + b.length];
        int i = 0, j = 0, k = 0;
        while (i < a.length && j < b.length) {
            if (a[i] <= b[j]) {
                result[k++] = a[i++];
            } else {
                result[k++] = b[j++];
            }
        }
        while (i < a.length) {
            result[k++] = a[i++];
        }
        while (j < b.length) {
            result[k++] = b[j++];
        }
        return result;
    }

  /** requestTimes[i] = second when request i arrives; sliding window rate limit. */
    public static int simulateRateLimit(List<Integer> requestTimes, int windowSeconds, int maxRequests) {
        Deque<Integer> window = new ArrayDeque<>();
        int accepted = 0;
        for (int t : requestTimes) {
            while (!window.isEmpty() && window.peekFirst() <= t - windowSeconds) {
                window.pollFirst();
            }
            if (window.size() < maxRequests) {
                window.addLast(t);
                accepted++;
            }
        }
        return accepted;
    }
}
