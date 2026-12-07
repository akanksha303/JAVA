package GreedyAlgorithm;


public class Parathesischecker {
    
    public static boolean checkvalid(String s){

        int low =0;
        int high =0;
        int n = s.length();

        for(int i=0; i<n; i++){
            char ch = s.charAt(i);

            if(ch=='('){
                low++;
                high++;
            }
            else if(ch==')'){
                low--;
                high++;
            }
            else{
                low--;
                high++;
            }
             if(high<0){
            return false;
        }
        if(low<0){
            low =0;
        }
        }
       
      return low==0;
    }
    public static void main(String[] args) {
        System.out.println(checkvalid("*(()"));   // false
        System.out.println(checkvalid("(*)"));    // true
        System.out.println(checkvalid("(*))"));   // true
    }
    
}
