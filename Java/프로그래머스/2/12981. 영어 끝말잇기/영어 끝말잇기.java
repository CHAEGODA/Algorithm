import java.util.HashSet;
import java.util.Set;

class Solution {
    public int[] solution(int n, String[] words) {
        Set<String> used = new HashSet<>();
        used.add(words[0]);

        for (int i = 1; i < words.length; i++) {
            String prev = words[i - 1];
            String curr = words[i];

            boolean isWrongChain = prev.charAt(prev.length() - 1) != curr.charAt(0);
            boolean isDuplicate = used.contains(curr);
            boolean isTooShort = curr.length() == 1;

            if (isWrongChain || isDuplicate || isTooShort) {
                int person = (i % n) + 1;
                int turn = (i / n) + 1;
                return new int[]{person, turn};
            }

            used.add(curr);
        }

        return new int[]{0, 0};
    }
}