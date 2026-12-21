package Graph;

import java.util.LinkedList;
import java.util.Queue;

class Pair {
    int row;
    int col;

    public Pair(int row, int col) {
        this.row = row;
        this.col = col;
    }
}

public class Number_of_Islands {
    public int numIslands(char[][] grid) { //raghav sir approch

        int m = grid.length;
        int n = grid[0].length;
        boolean[][] visited = new boolean[m][n];

        int count = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == '1' && !visited[i][j]) {
                    count++;
                    bfs(grid, visited, i, j);
                }
            }
        }
        return count;
    }

    public int numIslands2(char[][] grid) { //best solution in LC

        int m = grid.length;
        int n = grid[0].length;

        int count = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == '1') {
                    count++;
                    bfs2(grid, i, j);
                }
            }
        }
        return count;
    }

    public void bfs2(char[][] grid, int i, int j) {

        int m = grid.length;
        int n = grid[0].length;

        if (i < 0 || j >= n || i >= m || j < 0 || grid[i][j] != '1'){
            return;
        }

        grid[i][j] = '0';

        bfs2(grid, i, j + 1);
        bfs2(grid, i, j - 1);
        bfs2(grid, i + 1, j);
        bfs2(grid, i - 1, j);


    }

    public void bfs(char[][] grid, boolean[][] visited, int i, int j) {


        int m = grid.length;
        int n = grid[0].length;

        Queue<Pair> q = new LinkedList<>();

        visited[i][j] = true;

        q.add(new Pair(i, j));

        while (q.size() > 0) {
            Pair front = q.poll();

            int row = front.row;
            int col = front.col;

            if (col + 1 < n && grid[row][col + 1] == '1' && !visited[row][col + 1]) {
                visited[row][col + 1] = true;
                q.add(new Pair(row, col + 1));
            }

            if (col - 1 >= 0 && grid[row][col - 1] == '1' && !visited[row][col - 1]) {
                visited[row][col - 1] = true;
                q.add(new Pair(row, col - 1));
            }

            if (row + 1 < m && grid[row + 1][col] == '1' && !visited[row + 1][col]) {
                visited[row + 1][col] = true;
                q.add(new Pair(row + 1, col));
            }

            if (row - 1 >= 0 && grid[row - 1][col] == '1' && !visited[row - 1][col]) {
                visited[row - 1][col] = true;
                q.add(new Pair(row - 1, col));
            }
            }
        }
    }

