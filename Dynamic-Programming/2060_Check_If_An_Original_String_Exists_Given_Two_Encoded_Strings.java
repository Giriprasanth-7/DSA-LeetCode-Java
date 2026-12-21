class Solution {
    public boolean possiblyEquals(String s1, String s2) {
        Boolean[][][] memo = new Boolean[41][41][2001];
        return dfs(s1, s2, 0, 0, 0, memo);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff, Boolean[][][] memo) {
        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        if (memo[i][j][diff + 1000] != null) {
            return memo[i][j][diff + 1000];
        }

        boolean result = false;

        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {
            int num = 0;
            for (int k = i; k < s1.length() && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
                num = num * 10 + s1.charAt(k) - '0';
                result |= dfs(s1, s2, k + 1, j, diff + num, memo);
            }
        } else if (j < s2.length() && Character.isDigit(s2.charAt(j))) {
            int num = 0;
            for (int k = j; k < s2.length() && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
                num = num * 10 + s2.charAt(k) - '0';
                result |= dfs(s1, s2, i, k + 1, diff - num, memo);
            }
        } else if (diff > 0) {
            if (j < s2.length() && Character.isLetter(s2.charAt(j))) {
                result = dfs(s1, s2, i, j + 1, diff - 1, memo);
            }
        } else if (diff < 0) {
            if (i < s1.length() && Character.isLetter(s1.charAt(i))) {
                result = dfs(s1, s2, i + 1, j, diff + 1, memo);
            }
        } else {
            if (i < s1.length() && j < s2.length() &&
                s1.charAt(i) == s2.charAt(j)) {
                result = dfs(s1, s2, i + 1, j + 1, diff, memo);
            }
        }

        memo[i][j][diff + 1000] = result;
        return result;
    }
}
