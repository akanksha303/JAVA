package String;

public class MaximumDepth {
    public static int Drop(String s){
        int depth =0;
        int curr =0;

        for(char ch : s.toCharArray()){
            if(ch=='('){
                curr++;
                depth = Math.max(curr, depth);
            }
            else if(ch==')'){
                curr--;
            }
        }
        return depth;
    }

    public static void main(String[] args) {
        String s="(1+(2*3)+((8)/4))+1";
        System.out.println(Drop(s));
    }
    
}
