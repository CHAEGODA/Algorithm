import java.util.*;

class Solution {
    public int[] solution(String[] id_list, String[] report, int k) {
        int[] answer = new int[id_list.length];

        Map<String, Integer> indexMap = new HashMap<>();
        Map<String, Integer> countMap = new HashMap<>();

        for (int i = 0; i < id_list.length; i++) {
            indexMap.put(id_list[i], i);
        }

        Set<String> reportSet = new HashSet<>(Arrays.asList(report));

        for (String r : reportSet) {
            String[] parts = r.split(" ");

            String reported = parts[1];

            countMap.put(
                reported,
                countMap.getOrDefault(reported, 0) + 1
            );
        }

        for (String r : reportSet) {
            String[] parts = r.split(" ");

            String reporter = parts[0];
            String reported = parts[1];

            if (countMap.get(reported) >= k) {
                answer[indexMap.get(reporter)]++;
            }
        }

        return answer;
    }
}