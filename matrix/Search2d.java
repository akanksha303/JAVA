package matrix ;

public class Search2d{
    public static boolean search(int[][] nums, int target){

        int n = nums.length;
        int m = nums[0].length;

        int low =0;
        int high = (n*m)-1;

        while(low<=high){
            int mid = low+(high-low)/2;

            int row = mid/m;
            int col = mid%m;

            int midval = nums[row][col];

            if(midval == target){
                return true;
            }
            else if(midval<target){
                low = mid+1;
            }
            else{
                high = mid-1;
            }
        }

        return false;
    }

    public static void main(String[] args) {
       
          int[][] arr = {
            {1,  3,  5,  7},
            {10, 11, 16, 20},
            {23, 30, 34, 60}
        };

        System.out.println(search(arr, 3));  // Output: true
        System.out.println(search(arr, 13)); 
        
        
    }
    
}