package Recursion.Hard;
import  java.util.*;
public class Mcolor {
    public static boolean color(int V, List<List<Integer>> adj, int m){

        int[] color = new int[V];
        return solve(0, V, adj, m , color);

    }
    public  static  boolean solve(int node, int V, List<List<Integer>> adj, int m, int[] color){

        if(node ==V){
            return true;
        }

        for(int i=1; i<=m; i++){
            if(isSafe(node, adj, color,i)){
                color[node]=i;

                if(solve(node+1, V, adj, m, color));
                return true;
            }
            color[node] = 0;
        }
        return  false;
    }
      private static boolean isSafe(int node, List<List<Integer>> adj, int[] color, int c) {
        // Check all adjacent vertices
        for (int neighbor : adj.get(node)) {
            if (color[neighbor] == c) {
                return false; // Neighbor already uses color c
            }
        }
        return true;
    }
     public static void main(String[] args) {
        int V = 4; // Number of vertices
        int m = 3; // Number of colors

        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++) adj.add(new ArrayList<>());

        // Undirected graph edges: (0-1), (1-2), (2-3), (3-0), (0-2)
        int[][] edges = {{0, 1}, {1, 2}, {2, 3}, {3, 0}, {0, 2}};
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }

        System.out.println(color(V, adj, m)); // Output: true
    }
    
}
