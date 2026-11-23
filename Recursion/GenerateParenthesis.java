package Recursion;
import java.util.*;

public class GenerateParenthesis {
    public static List<String> generate(int n){
        List<String> res = new ArrayList<>();

        back(res, new StringBuilder(), 0,0, n);
        return res;

    }

    private static void back(List<String> res, StringBuilder sb, int open , int close, int n){

        if(sb.length()==2*n){
            res.add(sb.toString());
        }

        if(open<n){
            sb.append('(');
            back(res, sb, open+1, close, n);
            sb.deleteCharAt(sb.length()-1);
        }
        if(close<open){
            sb.append(')');
            back(res, sb, open, close+1, n);
            sb.deleteCharAt(sb.length()-1);
        }
    }
     public static void main(String[] args) {
        System.out.println(generate(3));
        // Output: ["((()))", "(()())", "(())()", "()(())", "()()()"]
    }
    
}
