package Graph;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

class Triplet2{
    int row;
    int col;
    int dis;

    public Triplet2(int row, int col, int dis){
        this.row = row;
        this.col = col;
        this.dis = dis;
    }
}

public class Distance_of_Nearest_1_in_Grid {
    public ArrayList<ArrayList<Integer>> nearest(int[][] grid) {
        // code here

        int m = grid.length;
        int n = grid[0].length;

        Queue<Triplet2> q = new LinkedList<>();

        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(grid[i][j] == 1) {
                    grid[i][j] = 100000;
                    q.add(new Triplet2(i, j, 0));

                }
            }
        }

        while(!q.isEmpty()){

            Triplet2 front = q.poll();
            int row = front.row;
            int col = front.col;

            if(row - 1 >= 0 && grid[row - 1][col] == 0){
                q.add(new Triplet2(row - 1, col, front.dis + 1));
                grid[row - 1][col] = front.dis + 1;
            }
            if(row + 1 < m && grid[row + 1][col] == 0){
                q.add(new Triplet2(row + 1, col, front.dis + 1));
                grid[row + 1][col] = front.dis + 1;
            }
            if(col + 1 < n && grid[row][col + 1] == 0){
                q.add(new Triplet2(row, col + 1, front.dis + 1));
                grid[row][col + 1] = front.dis + 1;
            }
            if(col - 1 >= 0 && grid[row][col - 1] == 0){
                q.add(new Triplet2(row, col - 1, front.dis + 1));
                grid[row][col - 1] = front.dis + 1;
            }

        }

        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();

        for(int i = 0; i < m; i++){
            ArrayList<Integer> list = new ArrayList<>();
            for(int j = 0; j < n; j++){
                if(grid[i][j] == 100000) grid[i][j] = 0;
                list.add(grid[i][j]);
            }
            ans.add(list);
        }

        return ans;
    }
}
