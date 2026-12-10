class Solution {
    public int[] solution(int[] arr, int[][] queries) {
        for (int[] q : queries) {
            int s = q[0], e = q[1], k = q[2];
            if (k == 0) {
                if (s == 0) arr[0]++;
                continue;
            }
            // s 이상인 첫 번째 k의 배수부터 k씩 건너뜀
            int start = ((s + k - 1) / k) * k;
            for (int i = start; i <= e; i += k) {
                arr[i]++;
            }
        }
        return arr;
    }
}