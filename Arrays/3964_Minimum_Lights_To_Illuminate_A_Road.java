class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                diff[Math.max(0, i - v)]++;
                diff[Math.min(n, i + v + 1)]--;
            }
        }

        int cover = 0, len = 0, ans = 0;

        for (int i = 0; i < n; i++) {
            cover += diff[i];

            if (cover == 0) {
                len++;
            } else {
                ans += (len + 2) / 3;
                len = 0;
            }
        }

        ans += (len + 2) / 3;
        return ans;
    }
}
