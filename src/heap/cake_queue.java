package heap;

import java.util.PriorityQueue;
import java.util.Scanner;

class pair implements Comparable<pair>{
    int number;
    int demand;

    public pair(int number, int demand){
        this.number = number;
        this.demand = demand;
    }

    public int compareTo(pair p){
        if(this.demand == p.demand) return this.number - p.number;

        return this.demand - p.demand;
    }

}
public class cake_queue {

    public static void main (String[] args) throws java.lang.Exception
    {
        // your code goes here

        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while(t-- > 0){
            int n = sc.nextInt();

            int[] arr = new int[n];

            for(int i = 0; i < n; i++){
                arr[i] = sc.nextInt();
            }
            PriorityQueue<pair> q = new PriorityQueue<>();

            for(int i = 0; i < n; i++){
                q.add(new pair(i + 1, arr[i]));
            }

            while(!q.isEmpty()){
                pair pre = q.poll();
                System.out.print(pre.number + " ");
            }
            System.out.println();
        }
    }
}
