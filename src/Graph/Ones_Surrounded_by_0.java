package Graph;

import java.util.LinkedList;
import java.util.Queue;

public class Ones_Surrounded_by_0 {

    public int cntOnes2(int[][] grid) { // by recursion
        // code here
        int m = grid.length;
        int n = grid[0].length;

        Queue<Pair> q = new LinkedList<>();
        boolean[][] visited = new boolean[m][n];

        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(i == 0 || i == m - 1 || j == 0 || j == n - 1){
                    if(grid[i][j] == 1) q.add(new Pair(i, j));
                }
            }
        }

        while(!q.isEmpty()){

            Pair front = q.poll();
            int row = front.row;
            int col = front.col;
            visited[row][col] = true;

            if(row - 1 >= 0 && grid[row - 1][col] == 1 && !visited[row - 1][col]){
                q.add(new Pair(row - 1, col));
                visited[row - 1][col] = true;
            }
            if(row + 1 < m && grid[row + 1][col] == 1 && !visited[row + 1][col]){
                q.add(new Pair(row + 1, col));
                visited[row + 1][col] = true;
            }
            if(col + 1 < n && grid[row][col + 1] == 1 && !visited[row][col + 1]){
                q.add(new Pair(row, col + 1));
                visited[row][col + 1] = true;
            }
            if(col - 1 >= 0 && grid[row][col - 1] == 1 && !visited[row][col - 1]){
                q.add(new Pair(row, col - 1));
                visited[row][col - 1] = true;
            }
        }

        int count = 0;
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(grid[i][j] == 1 && !visited[i][j]){
                    count++;
                }
            }
        }

        return count;
    }


    public int cntOnes(int[][] grid) {
        // code here
        int m = grid.length;
        int n = grid[0].length;

        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(i == 0 || i == m - 1 || j == 0 || j == n - 1){
                    if(grid[i][j] == 1) solve(grid, i, j);
                }
            }
        }

        int count = 0;
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(grid[i][j] == 1){
                    count++;
                }
            }
        }

        return count;
    }

    public void solve(int[][] grid, int i, int j){
        int m = grid.length;
        int n = grid[0].length;
        if(i < 0 || j < 0 || i >= m || j >= n || grid[i][j] != 1) return;

        grid[i][j] = 0;

        solve(grid, i - 1, j);
        solve(grid, i + 1, j);
        solve(grid, i, j + 1);
        solve(grid, i, j - 1);
    }
}
