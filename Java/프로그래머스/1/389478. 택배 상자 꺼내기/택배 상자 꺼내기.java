class Solution {
    public int solution(int n, int w, int num) {
        int[][] boxes = new int[(n + w - 1) / w][w];

        int number = 1;

        for (int i = 0; i < boxes.length; i++) {
            for (int j = 0; j < w; j++) {
                if (number > n) {
                    break;
                }

                if (i % 2 == 0) {
                    boxes[i][j] = number;
                } else {
                    boxes[i][w - 1 - j] = number;
                }

                number++;
            }
        }

        int targetRow = 0;
        int targetCol = 0;

        for (int i = 0; i < boxes.length; i++) {
            for (int j = 0; j < w; j++) {
                if (boxes[i][j] == num) {
                    targetRow = i;
                    targetCol = j;
                }
            }
        }

        int answer = 0;

        for (int i = targetRow; i < boxes.length; i++) {
            if (boxes[i][targetCol] != 0) {
                answer++;
            }
        }

        return answer;
    }
}