package SlidingWindow;

public class MaxOne {
    public static int flip(int[] arr, int k ){

        int n = arr.length;

        int l=0;
        int r =0;
        int count =0;
        int maxlen =0;

        while(r<n){
            if(arr[r]==0){
                count ++;
                
            }
            while(count>k){
                if(arr[l]==0){
                    count--;
                }
                l++;
            }
            
            maxlen = Math.max(maxlen, r-l+1);
            r++;
        }
        return maxlen;
    }
    public static void main(String[] args) {
         int[][] testNums = {
            {1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0},
            {0, 0, 1, 1, 0, 0, 1, 1, 1, 0, 1, 1, 0, 0, 0, 1, 1, 1, 1},
            {1, 0, 1, 1, 0, 1},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {1, 1, 1, 1, 1},
            {0, 1, 0, 1, 0},
            {0}
        };
        int[] testK = {2, 3, 0, 0, 2, 2, 3, 1};
        int[] expected = {6, 10, 2, 0, 2, 5, 5, 1};

        for (int i = 0; i < testNums.length; i++) {
            int result = flip(testNums[i], testK[i]);
            System.out.printf("Test %d | k=%d | Expected: %-2d | Got: %-2d | %s%n",
                i + 1, testK[i], expected[i], result, (result == expected[i] ? "PASS" : "FAIL"));
        }
    }
    
}
    

