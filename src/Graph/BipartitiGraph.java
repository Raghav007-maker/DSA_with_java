package Graph;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class BipartitiGraph {

    public boolean isBipartite(ArrayList<ArrayList<Integer>> adj) {
        // code here

        int m = adj.size();
        int[] visited = new int[m];

        for(int i = 0; i < m; i++){
            if(visited[i] == 0) if(!bfs(i, visited, adj)) return false;
        }

        return true;

    }

    private boolean bfs(int num, int[] visited, ArrayList<ArrayList<Integer>> adj) {

        Queue<Integer> q = new LinkedList<>();
        q.add(num);
        visited[num] = 1;// 1 --> green, 2 --> red

        while(!q.isEmpty()){

            int front = q.poll();
            for(int ele : adj.get(front)) {

                if(visited[ele] == 0){
                    q.add(ele);
                    visited[ele] = 3 - visited[front];
                }
                else if(visited[front] == visited[ele]){
                    return false;
                }
            }
        }
        return true;
    }
}
