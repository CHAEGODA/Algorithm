import java.util.*;

class Solution {
    public int solution(String s) {
        int answer = 0;
        int n = s.length();

        for (int i = 0; i < n; i++) {
            Stack<Character> stack = new Stack<>();
            boolean valid = true;

            for (int j = 0; j < n; j++) {
                char c = s.charAt((i + j) % n);

                if (c == '(' || c == '[' || c == '{') {
                    stack.push(c);
                } else {
                    if (stack.isEmpty()) {
                        valid = false;
                        break;
                    }

                    char top = stack.pop();

                    if (c == ')' && top != '(' ||
                        c == ']' && top != '[' ||
                        c == '}' && top != '{') {
                        valid = false;
                        break;
                    }
                }
            }

            if (valid && stack.isEmpty()) {
                answer++;
            }
        }

        return answer;
    }
}