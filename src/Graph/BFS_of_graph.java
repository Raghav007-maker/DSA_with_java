package Graph;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class BFS_of_graph {
    public ArrayList<Integer> bfs(ArrayList<ArrayList<Integer>> adj) {
        // code here

        int m = adj.size();

        ArrayList<Integer> list = new ArrayList<>();
        Queue<Integer> q = new LinkedList<>();
        boolean[] visited = new boolean[m];
        q.add(0);
        visited[0] = true;
        list.add(0);

        while(!q.isEmpty()){

            int idx = q.poll();

            for(int i = 0; i < adj.get(idx).size(); i++){

                int node = adj.get(idx).get(i);
                if(!visited[node]){
                    q.add(node);
                    visited[node] = true;
                    list.add(node);
                }
            }
        }

        return list;

    }
}
