package Graph;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Keys_and_Rooms {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {

        int n = rooms.size();
        Queue<Integer> q = new LinkedList<>();
        boolean[] visited = new boolean[n];
        visited[0] = true;
        q.add(0);

        isVisited(visited, rooms, q);

        for(boolean val : visited){
            if(!val) return false;
        }

        return true;
    }

    public void isVisited(boolean[] visited, List<List<Integer>> rooms, Queue<Integer> q){

        while(q.size() > 0){
            int open = q.poll();
            for(int i = 0; i < rooms.get(open).size(); i++){
                int room = rooms.get(open).get(i);
                if(!visited[room]){
                    q.add(room);
                    visited[room] = true;
                }
            }
        }
    }
}
