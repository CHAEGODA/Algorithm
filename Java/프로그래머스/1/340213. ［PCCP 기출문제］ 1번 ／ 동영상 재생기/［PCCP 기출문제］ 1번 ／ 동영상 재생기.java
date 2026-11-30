class Solution {
    public String solution(String video_len, String pos,
                           String op_start, String op_end,
                           String[] commands) {

        int videoLen = toSeconds(video_len);
        int current = toSeconds(pos);
        int opStart = toSeconds(op_start);
        int opEnd = toSeconds(op_end);

        // 시작 위치가 오프닝 구간이면 건너뛰기
        if (current >= opStart && current <= opEnd) {
            current = opEnd;
        }

        for (String command : commands) {

            if (command.equals("prev")) {
                current = Math.max(0, current - 10);
            } else {
                current = Math.min(videoLen, current + 10);
            }

            // 이동 후 오프닝 구간이면 건너뛰기
            if (current >= opStart && current <= opEnd) {
                current = opEnd;
            }
        }

        int minute = current / 60;
        int second = current % 60;

        return String.format("%02d:%02d", minute, second);
    }

    private int toSeconds(String time) {
        String[] parts = time.split(":");

        int minute = Integer.parseInt(parts[0]);
        int second = Integer.parseInt(parts[1]);

        return minute * 60 + second;
    }
}