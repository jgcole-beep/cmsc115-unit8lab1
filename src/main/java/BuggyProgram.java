public class BuggyProgram {

    // Method 1: nested conditionals
    public static String getGrade(int score) {
        if (score >= 90) {
            return "Exceeds";
        } else {
            if (score >= 80) {
                return "Meets";
            } else {
                return "Does Not Meet";
            }
        }
    }

    // Method 2: loop with array
    public static int sumEvenNumbers(int[] values) {
        if (values == null) {
            return 0;
        }

        int sum = 0;

        for (int i = 0; i < values.length; i++) {
            if (values[i] % 2 == 0) {
                sum += values[i];
            }
        }

        return sum;
    }

    // Method 3: loop with bounds (no array)
    public static int sumRange(int start, int end) {
        int low = Math.min(start, end);
        int high = Math.max(start, end);
        int sum = 0;

        for (int i = low; i <= high; i++) {
            sum += i;
        }

        return sum;
    }
}

