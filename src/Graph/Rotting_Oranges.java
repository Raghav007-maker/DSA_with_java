package Graph;


import java.util.LinkedList;
import java.util.Queue;

class Triplet{
    int row;
    int col;
    int sec;

    public Triplet(int row, int col, int sec){
        this.row = row;
        this.col = col;
        this.sec = sec;
    }
}

public class Rotting_Oranges {

    public int orangesRotting(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        Queue<Triplet> q = new LinkedList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 2) {
                    q.add(new Triplet(i, j, 0));
                }
            }
        }

        int ans = 0;

        while(!q.isEmpty()){

            Triplet front = q.poll();

            int row = front.row;
            int col = front.col;

            if (col + 1 < n && grid[row][col + 1] == 1) {
                grid[row][col + 1] = 2;
                q.add(new Triplet(row, col + 1, front.sec + 1));
            }

            if (col - 1 >= 0 && grid[row][col - 1] == 1) {
                grid[row][col - 1] = 2;
                q.add(new Triplet(row, col - 1, front.sec + 1));
            }

            if (row + 1 < m && grid[row + 1][col] == 1) {
                grid[row + 1][col] = 2;
                q.add(new Triplet(row + 1, col, front.sec + 1));
            }

            if (row - 1 >= 0 && grid[row - 1][col] == 1) {
                grid[row - 1][col] = 2;
                q.add(new Triplet(row - 1, col, front.sec + 1));
            }
            ans = Math.max(ans, front.sec);
        }

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    return -1;
                }
            }
        }

        return ans;
    }
}
