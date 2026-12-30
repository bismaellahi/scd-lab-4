public class DebugDemo {
    // BUGGY version: starts at 0, so all-negative arrays return 0
    public static int findMaxBuggy(int[] numbers) {
        int maxValue = 0;
        for (int n : numbers) {
            if (n > maxValue) {
                maxValue = n;
            }
        }
        return maxValue;
    }

    // FIXED version: start from the first element
    public static int findMax(int[] numbers) {
        int maxValue = numbers[0];
        for (int n : numbers) {
            if (n > maxValue) {
                maxValue = n;
            }
        }
        return maxValue;
    }

    public static void main(String[] args) {
        int[] data = {-5, -2, -9};
        System.out.println("Buggy: " + findMaxBuggy(data)); // 0 (wrong)
        System.out.println("Fixed: " + findMax(data));    // -2 (correct)
    }
}
