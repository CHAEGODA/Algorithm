import java.util.*;

class Solution {
    public int solution(String[] friends, String[] gifts) {
        int n = friends.length;

        Map<String, Integer> map = new HashMap<>();
        int[][] count = new int[n][n];
        int[] score = new int[n];
        int[] next = new int[n];

        for (int i = 0; i < n; i++) {
            map.put(friends[i], i);
        }

        for (String gift : gifts) {
            String[] parts = gift.split(" ");

            int from = map.get(parts[0]);
            int to = map.get(parts[1]);

            count[from][to]++;

            score[from]++;
            score[to]--;
        }

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {

                if (count[i][j] > count[j][i]) {
                    next[i]++;
                } else if (count[i][j] < count[j][i]) {
                    next[j]++;
                } else {
                    if (score[i] > score[j]) {
                        next[i]++;
                    } else if (score[i] < score[j]) {
                        next[j]++;
                    }
                }
            }
        }

        int answer = 0;

        for (int i = 0; i < n; i++) {
            answer = Math.max(answer, next[i]);
        }

        return answer;
    }
}