package Graph;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

class Pair2{

    int child;
    int parent;

    public Pair2(int child, int parent){
        this.child = child;
        this.parent = parent;
    }
}
public class Undirected_Graph_Cycle {

    public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {

        int m = adj.size();
        boolean[] visited = new boolean[m];

        for(int st = 0; st < m; st++){
            if(!visited[st]) if(bfs(adj, visited, st)) return true;
        }
        return false;
    }

    public boolean bfs(ArrayList<ArrayList<Integer>> adj, boolean[] visited, int st){

        Queue<Pair2> q = new LinkedList<>();

        q.add(new Pair2(st, -1));
        visited[st] = true;

        while(!q.isEmpty()){

            Pair2 front = q.poll();
            int idx = front.child;
            int parent = front.parent;

            for(int i = 0; i < adj.get(idx).size(); i++){
                int child = adj.get(idx).get(i);
                if(!visited[child]){
                    q.add(new Pair2(child, idx));
                    visited[child] = true;
                }
                else if(child != parent){
                    return true;
                }
            }
        }

        return false;
    }
}
