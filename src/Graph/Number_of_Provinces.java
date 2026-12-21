package Graph;

import java.util.LinkedList;
import java.util.Queue;

public class Number_of_Provinces {

    public int findCircleNum(int[][] isConnected) {

        int count = 0;
        int n = isConnected.length;

        boolean[] Visited = new boolean[n + 1];

        for(int i = 1; i <= n; i++){

            if(!Visited[i]){
                bfs(i, Visited, isConnected);
                count++;
            }
        }
        return count;
    }

    private void bfs(int num, boolean[] visited, int[][] isConnected) {

        Queue<Integer> q = new LinkedList<>();

        int n = isConnected.length;
        q.offer(num);
        visited[num] = true;

        while(!q.isEmpty()){

            int size = q.size();

            for(int i = 0; i < size; i++){

                int peek = q.poll();
                int row = peek - 1;
                for(int col = 0; col < n; col++){
                    if(isConnected[row][col] == 1 && !visited[col + 1]){
                        q.add(col + 1);
                        visited[col + 1] = true;
                    }
                }
            }
        }
    }
}
