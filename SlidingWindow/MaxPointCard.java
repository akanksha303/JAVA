package SlidingWindow;

public class MaxPointCard {
    public static int cards(int[] arr, int k){
        int n = arr.length;
        int l =0;
        int r =n-1;
        int len =0;
        int sum =0;

        while(len<k ){
            if(arr[l]>arr[r]){
                sum = arr[l]+sum;
                len ++;
                l++;
            }
            else{
                sum = arr[r]+sum;
                len++;
                r--;
            }

        }
        return sum;
    }
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6};
        int k =3;
        System.out.println(cards(arr,k));
    }
    
}
