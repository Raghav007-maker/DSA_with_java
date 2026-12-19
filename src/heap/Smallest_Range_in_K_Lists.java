package heap;

import java.util.ArrayList;
import java.util.PriorityQueue;

class Triplet2 implements Comparable<Triplet2> {
    int num;
    int x;
    int y;

    public Triplet2(int num, int x, int y){
        this.num = num;
        this.x = x;
        this.y = y;
    }

    public int compareTo(Triplet2 other){
        return this.num - other.num;
    }
}

public class Smallest_Range_in_K_Lists {
    public ArrayList<Integer> findSmallestRange(int[][] mat) {
        // code here
        ArrayList<Integer> list = new ArrayList<>();

        PriorityQueue<Triplet2> pq = new PriorityQueue<>();

        //        pq.add(new Triplet2(mat[0][0], 0, 0));
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;


        for(int i = 0; i < mat.length; i++){

            max = Math.max(mat[i][0], max);
            min = Math.min(mat[i][0], min);
            pq.add(new Triplet2(mat[i][0], i, 0));
        }

        int a = min, b = max;

        while(true){

            Triplet2 t = pq.poll();
            int row = t.x;
            int col = t.y;
            int num = t.num;

            if(max - num < b - a || (max - num == b - a && num < a)) {
                a = num;
                b = max;
            }

            if(col >= mat[row].length - 1) break;
            max = Math.max(mat[row][col + 1], max);

            pq.add(new Triplet2(mat[row][col + 1], row,col + 1));
        }

        list.add(a);
        list.add(b);

        return list;
    }
}
