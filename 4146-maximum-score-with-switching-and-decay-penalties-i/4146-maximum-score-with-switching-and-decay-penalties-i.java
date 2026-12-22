class Solution {
    int n;
    int[][] ev;
    int[][] tc;
    int[] dc;
    long[][][] memo;
    boolean[][][] done;
    public long maxScore(int[][] events, int[][] transitionCost, int[] decay) {
        n = events.length;
        ev = events;
        tc = transitionCost;
        dc = decay;
        memo = new long[n + 1][3][n + 2];
        done = new boolean[n + 1][3][n + 2];
        long answer = Long.MIN_VALUE;
        for (int s = 0; s < 3; s++) {
            answer = Math.max(answer, events[0][s] + solve(1, s, 1));
        }
        return answer;
    }
    long solve(int i, int state, int run) {
        if (i == n) return 0;
        if (done[i][state][run]) return memo[i][state][run];
        long best = Long.MIN_VALUE;
        for (int next = 0; next < 3; next++) {
            long penalty;
            int newRun;
            if (next == state) {
                penalty = (long) dc[state] * run;
                newRun = run + 1;
            } else {
                penalty = tc[state][next];
                newRun = 1;
            }
            long score = ev[i][next] - penalty + solve(i + 1, next, newRun);
            best = Math.max(best, score);
        }
        done[i][state][run] = true;
        memo[i][state][run] = best;
        return best;
    }
}