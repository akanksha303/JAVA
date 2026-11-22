package BinarySearch;

public class PeakElement {
    public static int peak(int[] nums, int k){
        int n = nums.length;
        int start =0;
        int end = n-1;

        while(start<=end){

            int mid = start+(end-start)/2;

            if(nums[mid-1]<nums[mid] && nums[mid+1]<nums[mid]){
                return mid;
            }

            else if(nums[mid-1]<nums[mid]){
                start = mid+1;
            }
            else{
                end = mid-1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 5, 1};
        int  k = 7;
        System.out.println(peak(arr,k));
    }
    
}
