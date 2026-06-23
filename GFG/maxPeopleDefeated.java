class Solution {
    int maxPeopleDefeated(int p) {
        long sum = 0;
        int count = 0;

        for (long i = 1; ; i++) {
            sum += i * i;

            if (sum > p)
                break;

            count++;
        }

        return count;
    }
}
