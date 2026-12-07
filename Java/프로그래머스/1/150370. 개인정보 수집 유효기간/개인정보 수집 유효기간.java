import java.util.*;

class Solution {
    public int[] solution(String today, String[] terms, String[] privacies) {
        List<Integer> answer = new ArrayList<>();
        Map<String, Integer> map = new HashMap<>();

        for (String term : terms) {
            String[] parts = term.split(" ");
            String name = parts[0];
            int period = Integer.parseInt(parts[1]);

            map.put(name, period);
        }

        int todayDays = toDays(today);

        for (int i = 0; i < privacies.length; i++) {
            String[] parts = privacies[i].split(" ");

            String date = parts[0];
            String name = parts[1];

            int collectedDays = toDays(date);
            int validDays = map.get(name) * 28;

            if (collectedDays + validDays <= todayDays) {
                answer.add(i + 1);
            }
        }

        return answer.stream().mapToInt(Integer::intValue).toArray();
    }

    private int toDays(String date) {
        String[] parts = date.split("\\.");

        int year = Integer.parseInt(parts[0]);
        int month = Integer.parseInt(parts[1]);
        int day = Integer.parseInt(parts[2]);

        return year * 12 * 28 + month * 28 + day;
    }
}