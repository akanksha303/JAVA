package matrix;

public class Search2d2 {

    public static boolean search(int[][] nums, int k){
        int n = nums.length;
        int m = nums[0].length;

        int row = 0;
        int col = m-1;

        while(row<n && col>=0){
            int current = nums[row][col];

            if(current == k){
                return true;
            }
            else if(current>k){
                col--;
            }
            else {
                row++;
            }
        }


        return false;


    }
      public static void main(String[] args) {
        int[][] matrix = {
            {1,  4,  7, 11, 15},
            {2,  5,  8, 12, 19},
            {3,  6,  9, 16, 22},
            {10, 13, 14, 17, 24},
            {18, 21, 23, 26, 30}
        };

        System.out.println(search(matrix, 5));  // Output: true
        System.out.println(search(matrix, 20)); // Output: false
    }
    
}
