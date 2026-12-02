import java.util.*;

class Solution {
    public List<List<Integer>> combine(int n, int k) {
        // Store all completed combinations.
        List<List<Integer>> result = new ArrayList<>();

        // Begin with an empty combination and candidates starting at 1.
        backtrack(1, n, k, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int start, int n, int k,
                           List<Integer> current,
                           List<List<Integer>> result) {
        // Save a copy because current is modified during backtracking.
        if (current.size() == k) {
            result.add(new ArrayList<>(current));
            return;
        }

        // Calculate how many more numbers we need.
        int needed = k - current.size();

        // Stop where too few numbers would remain to finish.
        int lastCandidate = n - needed + 1;

        for (int num = start; num <= lastCandidate; num++) {
            // Choose this number.
            current.add(num);

            // Only consider larger numbers to avoid duplicates.
            backtrack(num + 1, n, k, current, result);

            // Undo this choice before trying the next number.
            current.remove(current.size() - 1);
        }
    }
}
