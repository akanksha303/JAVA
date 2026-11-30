package Recursion.Hard;

import java.util.ArrayList;
import java.util.List;

public class Palindrome {
    //check for palindrome
    private static boolean isPlan(String s, int start, int end){
        while(start<end){
            if(s.charAt(start)!=s.charAt(end)){
                return false;
            }
        }
        return true;
    }

    //backtrain funciton
    public static List<List<String>> partition(String s) {
        List<List<String>> result = new ArrayList<>();
        back(s, 0, new ArrayList<>(), result);
        return result;
    }

    private static  void back(String s, int start, List<String> curr, List<List<String>> res){
        if(start==s.length()){
            res.add(new ArrayList<>(curr));
            return;
        }
        for(int i=0; i<s.length(); i++){
            if(isPlan(s, start, i)){
                curr.add(s.substring(start, i+1));
                back(s, start, curr, res);
                curr.remove(curr.size()-1);
            }
        }
    }
     public static void main(String[] args) {
        System.out.println(partition("aab")); // Output: [[a, a, b], [aa, b]]
    }
    
}
