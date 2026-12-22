package SlidingWindow;
import java.util.*;

public class FruitBasket {
    public static int fruits(int[] arr){
        int n = arr.length;

        int left =0;
        int mafruit =0;

        HashMap<Integer , Integer> basked = new HashMap<>();

        for(int right =0; right <n; right++){
            basked.put(arr[right] , basked.getOrDefault(arr[right],0)+1);

            while(basked.size()>2){
                int leftf = arr[left];
                basked.put(leftf, basked.get(leftf)-1);

                if(basked.get(leftf)==0){
                    basked.remove(leftf);
                }
                left++;
            }
            mafruit = Math.max(mafruit, right - left+1);
        }
        return mafruit;          
        }

        public static void main(String[] args) {
             int[][] testInputs = {
            {1, 2, 1},                 // Standard 2 types -> Expected: 3
            {0, 1, 2, 2},              // Drop first element -> Expected: 3
            {1, 2, 3, 2, 2},           // Subarray in the middle/end -> Expected: 4
            {3, 3, 3, 1, 2, 1, 1, 2, 3, 3, 4}, // Multiple switches -> Expected: 5
            {5},                       // Single element -> Expected: 1
            {2, 2, 2, 2},              // Only 1 unique fruit type -> Expected: 4
            {}                         // Empty array -> Expected: 0
        };

        int[] expected = {3, 3, 4, 5, 1, 4, 0};

        for (int i = 0; i < testInputs.length; i++) {
            int result = fruits(testInputs[i]);
            System.out.printf("Test %d %s -> Expected: %d, Got: %d [%s]%n",
                i + 1,
                Arrays.toString(testInputs[i]),
                expected[i],
                result,
                (result == expected[i] ? "PASS" : "FAIL")
            );
        }
        }
    
}
