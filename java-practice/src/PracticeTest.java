import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class PracticeTest {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        System.out.println("=== Java 21 Practice Tests ===\n");

        testFizzBuzz();
        testCountDroppedRequests();
        testUniformSubstring();
        testRebalancePortfolio();
        testSecondLargest();
        testIsValidParentheses();
        testCountWords();
        testReverseWords();
        testTwoSum();
        testMergeSorted();
        testRateLimit();

        System.out.println("\n=== Results: " + passed + " passed, " + failed + " failed ===");
        if (failed > 0) {
            System.out.println("Fix failing tests in exercises/Exercises.java and run again.");
            System.exit(1);
        }
        System.out.println("All tests passed! Great work.");
    }

    private static void check(String name, boolean ok) {
        if (ok) {
            passed++;
            System.out.println("  PASS  " + name);
        } else {
            failed++;
            System.out.println("  FAIL  " + name);
        }
    }

    private static void testFizzBuzz() {
        System.out.println("-- fizzBuzz --");
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        PrintStream oldOut = System.out;
        System.setOut(new PrintStream(buffer));
        Exercises.fizzBuzz(15);
        System.setOut(oldOut);

        String[] lines = buffer.toString().trim().split("\n");
        check("15 lines for n=15", lines.length == 15);
        check("line 3 is Fizz", lines[2].equals("Fizz"));
        check("line 5 is Buzz", lines[4].equals("Buzz"));
        check("line 15 is FizzBuzz", lines[14].equals("FizzBuzz"));
    }

    private static void testCountDroppedRequests() {
        System.out.println("-- countDroppedRequests --");
        check("example [1,-1,-1,1]", Exercises.countDroppedRequests(List.of(1, -1, -1, 1)) == 1);
        check("sample 0", Exercises.countDroppedRequests(List.of(-1, -1, 2, -1, 1, -1)) == 2);
        check("no drops", Exercises.countDroppedRequests(List.of(3, -1, -1, -1)) == 0);
    }

    private static void testUniformSubstring() {
        System.out.println("-- uniformSubstring --");
        check("abcddddd -> 5", Exercises.uniformSubstring("abcddddd") == 5);
        check("aaabbbaaa -> 3", Exercises.uniformSubstring("aaabbbaaa") == 3);
        check("single char -> 1", Exercises.uniformSubstring("a") == 1);
    }

    private static void testRebalancePortfolio() {
        System.out.println("-- rebalancePortfolio --");
        Map<String, Integer> cur = Map.of("Asset1", 60, "Asset2", 30, "Asset3", 10);
        Map<String, Integer> tgt = Map.of("Asset1", 50, "Asset2", 40, "Asset3", 10);
        Map<String, Integer> r = Exercises.rebalancePortfolio(cur, tgt);
        check("Asset1 -10", r.get("Asset1") == -10);
        check("Asset2 +10", r.get("Asset2") == 10);
        check("Asset3 0", r.get("Asset3") == 0);
    }

    private static void testSecondLargest() {
        System.out.println("-- secondLargest --");
        check("[3,1,4,4,2] -> 3", Exercises.secondLargest(new int[] { 3, 1, 4, 4, 2 }) == 3);
        check("[10, 10, 9] -> 9", Exercises.secondLargest(new int[] { 10, 10, 9 }) == 9);
    }

    private static void testIsValidParentheses() {
        System.out.println("-- isValidParentheses --");
        check("()[]{} true", Exercises.isValidParentheses("()[]{}"));
        check("(] false", !Exercises.isValidParentheses("(]"));
        check("empty true", Exercises.isValidParentheses(""));
    }

    private static void testCountWords() {
        System.out.println("-- countWords --");
        check("hello world -> 2", Exercises.countWords("hello world") == 2);
        check("blank -> 0", Exercises.countWords("   ") == 0);
    }

    private static void testReverseWords() {
        System.out.println("-- reverseWords --");
        check("hello world", Exercises.reverseWords("hello world").equals("world hello"));
        check("single word", Exercises.reverseWords("java").equals("java"));
    }

    private static void testTwoSum() {
        System.out.println("-- twoSum --");
        int[] r = Exercises.twoSum(new int[] { 2, 7, 11, 15 }, 9);
        check("2+7=9", r != null && r[0] == 0 && r[1] == 1);
    }

    private static void testMergeSorted() {
        System.out.println("-- mergeSorted --");
        int[] m = Exercises.mergeSorted(new int[] { 1, 3, 5 }, new int[] { 2, 4, 6 });
        check("merged array", Arrays.equals(m, new int[] { 1, 2, 3, 4, 5, 6 }));
    }

    private static void testRateLimit() {
        System.out.println("-- simulateRateLimit --");
        // window=10s, max 2 requests: times 1,2,3 -> accept 1,2 reject 3; 11 accepts again
        int accepted = Exercises.simulateRateLimit(List.of(1, 2, 3, 11), 10, 2);
        check("rate limit accepts 3", accepted == 3);
    }
}
