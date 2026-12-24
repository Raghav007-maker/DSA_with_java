package Graph;

import java.util.ArrayList;

public class edges_to_adj_list {
    public static void main(String[] args) {

        int n = 4; //vertices or nodes
        int[][] edge = {{0,1}, {0, 2}, {1, 2}, {2, 3}};

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for(int i = 0; i < n; i++){
            adj.add(new ArrayList<>());
        }

        for(int i = 0; i < edge.length; i++){
            int u = edge[i][0];
            int v = edge[i][1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }
    }
}
