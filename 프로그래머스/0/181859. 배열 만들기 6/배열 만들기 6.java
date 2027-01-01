import java.util.Arrays;

class Solution {
    public int[] solution(int[] arr) {
        int[] stk = new int[arr.length];
        int top = 0;

        for (int x : arr) {
            if (top > 0 && stk[top - 1] == x) {
                top--;
            } else {
                stk[top++] = x;
            }
        }

        if (top == 0) return new int[]{-1};
        return Arrays.copyOf(stk, top);
    }
}