import java.util.Arrays;

class Solution {
    public int solution(int a, int b, int c, int d) {
        int[] n = {a, b, c, d};
        Arrays.sort(n);

        // 1) 네 개 모두 같음
        if (n[0] == n[3]) {
            return 1111 * n[0];
        }

        // 2) 세 개 같음
        if (n[0] == n[2] || n[1] == n[3]) {
            int p = n[1];                          // 가운데 값은 항상 세 개짜리에 속함
            int q = (n[0] == n[2]) ? n[3] : n[0];
            return (10 * p + q) * (10 * p + q);
        }

        // 3) 두 개씩 두 쌍
        if (n[0] == n[1] && n[2] == n[3]) {
            return (n[0] + n[2]) * Math.abs(n[0] - n[2]);
        }

        // 4) 한 쌍 + 서로 다른 두 개
        if (n[0] == n[1]) return n[2] * n[3];
        if (n[1] == n[2]) return n[0] * n[3];
        if (n[2] == n[3]) return n[0] * n[1];

        // 5) 모두 다름
        return n[0];
    }
}