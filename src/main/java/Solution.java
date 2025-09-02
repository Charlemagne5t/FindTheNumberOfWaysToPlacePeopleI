import java.util.Arrays;
import java.util.Comparator;

class Solution {
    public int numberOfPairs(int[][] points) {
        Arrays.sort(points, Comparator.comparingInt((int[] a) -> a[1]).thenComparing((int[] a) -> -a[0]));
        int res = 0;
        for(int i = 0; i < points.length; i++) {
            int maxY = Integer.MIN_VALUE;
            for(int j = i + 1; j < points.length; j++) {
                if(points[j][0] <= points[i][0]) {
                    if(points[j][0] > maxY) {
                        maxY = points[j][0];
                        res++;
                    }
                }    
            }
        }

        return res;
    }
}