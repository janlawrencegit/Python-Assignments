import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/** Verifies that Solutions.java passes all tests (reference check). */
public class VerifySolutions {

    public static void main(String[] args) {
        int failed = 0;

        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        PrintStream oldOut = System.out;
        System.setOut(new PrintStream(buffer));
        Solutions.fizzBuzz(15);
        System.setOut(oldOut);
        String[] lines = buffer.toString().trim().split("\n");
        if (lines.length != 15 || !lines[14].equals("FizzBuzz")) failed++;

        if (Solutions.countDroppedRequests(List.of(1, -1, -1, 1)) != 1) failed++;
        if (Solutions.uniformSubstring("abcddddd") != 5) failed++;

        Map<String, Integer> cur = Map.of("Asset1", 60, "Asset2", 30, "Asset3", 10);
        Map<String, Integer> tgt = Map.of("Asset1", 50, "Asset2", 40, "Asset3", 10);
        Map<String, Integer> r = Solutions.rebalancePortfolio(cur, tgt);
        if (r.get("Asset1") != -10 || r.get("Asset2") != 10) failed++;

        if (Solutions.secondLargest(new int[] { 3, 1, 4, 4, 2 }) != 3) failed++;
        if (!Solutions.isValidParentheses("()[]{}")) failed++;
        if (Solutions.countWords("hello world") != 2) failed++;
        if (!Solutions.reverseWords("hello world").equals("world hello")) failed++;

        int[] two = Solutions.twoSum(new int[] { 2, 7, 11, 15 }, 9);
        if (two == null || two[0] != 0 || two[1] != 1) failed++;

        if (!Arrays.equals(Solutions.mergeSorted(new int[] { 1, 3, 5 }, new int[] { 2, 4, 6 }),
                new int[] { 1, 2, 3, 4, 5, 6 })) failed++;

        if (Solutions.simulateRateLimit(List.of(1, 2, 3, 11), 10, 2) != 3) failed++;

        if (failed == 0) {
            System.out.println("Solutions: all reference tests OK");
        } else {
            System.out.println("Solutions: " + failed + " reference tests FAILED");
            System.exit(1);
        }
    }
}
