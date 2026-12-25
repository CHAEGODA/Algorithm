import java.util.HashSet;
import java.util.Set;

class Solution {
    public int solution(int[] elements) {
        int n = elements.length;
        int[] prefix = new int[2 * n + 1];

        for (int i = 0; i < 2 * n; i++) {
            prefix[i + 1] = prefix[i] + elements[i % n];
        }

        Set<Integer> sums = new HashSet<>();
        for (int length = 1; length <= n; length++) {
            for (int start = 0; start < n; start++) {
                sums.add(prefix[start + length] - prefix[start]);
            }
        }
        return sums.size();
    }
}