class Solution {
    static int minCount = Integer.MAX_VALUE;

    public int solution(String begin, String target, String[] words) {
        boolean[] used = new boolean[words.length];
        int len = words.length;

        bfs(0, begin, target, words, used, len, 0);

        return minCount == Integer.MAX_VALUE ? 0 : minCount;
    }

    private int bfs(int lev, String begin, String target,
                      String[] words, boolean[] used, int len, int count) {
        if (begin.equals(target)) {
            if (count < minCount) {
                minCount = count;
            }
            return minCount;
        }

        if (lev == len) {
            return minCount;
        }

        for (int j = 0; j < len; j++) {
            if (used[j]) continue;

            String word = words[j];
            if (!run(begin, word)) continue;

            used[j] = true;
            bfs(lev + 1, word, target, words, used, len, count + 1);
            used[j] = false;
        }

        return minCount;
    }

    static boolean run(String a, String b) {
        int diff = 0;
        for (int i = 0; i < a.length(); i++) {
            if (a.charAt(i) != b.charAt(i)) diff++;
        }
        return diff == 1;
    }
}