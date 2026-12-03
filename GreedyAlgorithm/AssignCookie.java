package GreedyAlgorithm;

import  java.util.*;

public class AssignCookie {
    public static int cookie(int[] s, int[] g){
        Arrays.sort(s);
        Arrays.sort(g);

        int child =0;
        int cookie =0;

        while(child<s.length && cookie<g.length){
            if(s[cookie]>=g[child]){
                child++;
            }
            cookie++;
        }
        return child;
    } 
    public static void main(String[] args) {
        int[] s ={};
        int[] g ={};

        System.out.println(cookie(s, g));
    }
    
}
