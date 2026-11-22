package matrix;

public class FindRow1 {
    public static int number(int[][] mat, int l){

        int count =0;
        int n = mat[0].length;
        for(int i=0; i<n; i++){

            if(mat[l][i]==1){
                count++;
            }
            
        }
        return count;
    }

    public static int search(int[][] nums){
        int n = nums.length;
        

        int ans =0;
        int max=0;
        int index=-1;

        for(int i=0; i<n; i++){
            ans = number(nums, i);
            if(ans>max){
                index = i;
                max=ans;
            }
        }

        return index;
    }  

    //Binary Search Approach
    public static int countOnes(int[] row){
        int low =0;
        int high = row.length-1;
        int firstone = row.length;


        while(low<=high){
            int mid = low+(high-low)/2;

            if(row[mid]==1){
                firstone = mid;
                high = mid-1;
            }
            else{
                low = mid+1;
            }
        }
        //this works because the rows is in sorted order
        return row.length - firstone;
    }

    public static int check(int[][] nums){
        int n = nums.length;
        int max = 0;
        int index =-1;

         for (int i = 0; i < n; i++) {
            int ans = countOnes(nums[i]); // Uses Binary Search!
            if (ans > max) {
                index = i;
                max = ans;
            }
        }
        return index;


    }

   public static void main(String[] args) {
     int[][] arr = {
            {1, 1, 1},
            {0, 0, 1},
            {0, 0, 0}
        };

        System.out.println(search(arr));
    
   }
}