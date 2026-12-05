import java.util.*;

class Solution {
    public int solution(String message, int[][] spoiler_ranges) {
        boolean[] hidden = new boolean[message.length()];

        for (int[] range : spoiler_ranges) {
            for (int i = range[0]; i <= range[1]; i++) {
                hidden[i] = true;
            }
        }

        Set<String> normalWords = new HashSet<>();
        List<String> spoilerWords = new ArrayList<>();

        String[] words = message.split(" ");
        int index = 0;

        for (String word : words) {
            boolean isSpoiler = false;

            for (int i = 0; i < word.length(); i++) {
                if (hidden[index + i]) {
                    isSpoiler = true;
                    break;
                }
            }

            if (isSpoiler) {
                spoilerWords.add(word);
            } else {
                normalWords.add(word);
            }

            index += word.length() + 1;
        }

        Set<String> used = new HashSet<>();
        int answer = 0;

        for (String word : spoilerWords) {
            if (!normalWords.contains(word) && !used.contains(word)) {
                answer++;
            }

            used.add(word);
        }

        return answer;
    }
}