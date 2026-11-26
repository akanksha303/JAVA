package Recursion;

import java.util.*;

public class BinaryCons1 {
     //With list of string
     public static void gen(int n, String curr, char last, List<String> res){

        if(curr.length()==n){
            res.add(curr);
            return;
        }

        gen(n, curr+"0", '0', res);
        if(last!='1'){
            gen(n, curr+"1", '1', res);
        }
     }

     //List of list
     public static void list(int n, int last , List<Integer> curr, List<List<Integer>> res){
        if(curr.size()==n){
        res.add(new ArrayList<>(curr));
        return ;
        }

        curr.add(0);
        list(n, 0, curr, res);
        curr.remove(curr.size()-1);
        if(last!=1){
            curr.add(1);
            list(n, 1, curr, res);
            curr.remove(curr.size()-1);

        }


     }


     public static void main(String[] args) {
        int n =3;
        List<String> arr = new ArrayList<>();
        gen(n, "",'0',arr);
        System.out.println(arr);


        int r = 4;
        List<List<Integer>> map = new ArrayList<>();

        list(r, 0, new ArrayList<>(), map);
     }

    }   
