import java.util.*;

class Solution {
    public int[] solution(int n, int[] slicer, int[] num_list) {
        int a = slicer[0], b = slicer[1], c = slicer[2];
        int start = a, end = b, step = 1;

        switch (n) {
            case 1: start = 0; break;
            case 2: end = num_list.length - 1; break;
            case 3: break;
            case 4: step = c; break;
        }

        List<Integer> list = new ArrayList<>();
        for (int i = start; i <= end; i += step) {
            list.add(num_list[i]);
        }

        return list.stream().mapToInt(Integer::intValue).toArray();
    }
}