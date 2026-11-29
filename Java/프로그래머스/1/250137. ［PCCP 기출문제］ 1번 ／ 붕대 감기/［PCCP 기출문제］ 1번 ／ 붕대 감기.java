class Solution {
    public int solution(int[] bandage, int health, int[][] attacks) {
        int maxHealth = health;
        int currentHealth = health;

        int t = bandage[0];
        int x = bandage[1];
        int y = bandage[2];

        int success = 0;
        int attackIdx = 0;

        int lastTime = attacks[attacks.length - 1][0];

        for (int time = 1; time <= lastTime; time++) {

            if (time == attacks[attackIdx][0]) {
                currentHealth -= attacks[attackIdx][1];
                success = 0;

                if (currentHealth <= 0) {
                    return -1;
                }

                attackIdx++;

            } else {
                currentHealth += x;
                success++;

                if (success == t) {
                    currentHealth += y;
                    success = 0;
                }

                currentHealth = Math.min(currentHealth, maxHealth);
            }
        }

        return currentHealth;
    }
}