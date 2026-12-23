package SlidingWindow;

public class NiceSubarrays {

    public static int numberOfSubarrays(int[] nums, int k){

        int n = nums.length;

        int r =0;
        int l = 0;

        int countodd=0;
        int count =0;

        while(r<n){

            if(nums[r]%2!=0){
                countodd++;
            }

            if(countodd==k){
                count++;
            }
            while(countodd>k){
                if(nums[l]%2!=0){
                    countodd--;

                }           
                l++;
             }
             r++;
        }
        return count;
        
    }
}
