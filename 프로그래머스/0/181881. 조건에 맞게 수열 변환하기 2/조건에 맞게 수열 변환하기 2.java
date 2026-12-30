class Solution {
    public int solution(int[] arr) {
        // 1~100 각 값이 더 이상 변하지 않을 때까지 걸리는 횟수를 미리 계산
        int[] steps = new int[101];
        for (int v = 1; v <= 100; v++) {
            int cur = v, cnt = 0;
            while (true) {
                int next = cur;
                if (cur >= 50 && cur % 2 == 0) next = cur / 2;
                else if (cur < 50 && cur % 2 == 1) next = cur * 2 + 1;
                if (next == cur) break;
                cur = next;
                cnt++;
            }
            steps[v] = cnt;
        }

        int answer = 0;
        for (int a : arr) {
            answer = Math.max(answer, steps[a]);
        }
        return answer;
    }
}