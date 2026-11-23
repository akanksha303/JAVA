package String;

public class NumberOfSubstring {
    public static int number(String s){
        int n = s.length();
        int total = n *(n+1)/2;
        
        return(total);
    }

    public static void x(String s){
        for(int i=0; i<s.length(); i++){
            for(int j=i+1; j<=s.length(); j++){
                System.out.println((s.substring(i,j)));
                
            }
        }
    }
    //Without using substring 

    public static void str(String str) {

        for (int i = 0; i < str.length(); i++) {
            for (int j = i; j < str.length(); j++) {
                
                // Print characters from start (i) to end (j)
                for (int k = i; k <= j; k++) {
                    System.out.print(str.charAt(k));
                }
                System.out.println(); // Move to next line after printing one substring
            }
        }
    }


    public static void main(String[] args) {
        String text = "abc";

        int count =0;
        int n = text.length();
        for(int i=0; i<n; i++){
            StringBuilder sub = new StringBuilder();

            for(int j= i; j<n; j++){
                sub.append(text.charAt(j));
                System.out.println(sub.toString());
                count++;
            }
        }
        System.out.println("Total substrings: " + count);
    }
    
}
