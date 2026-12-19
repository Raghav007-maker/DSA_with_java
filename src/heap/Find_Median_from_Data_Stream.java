package heap;

import java.util.Collections;
import java.util.PriorityQueue;

public class Find_Median_from_Data_Stream {

    PriorityQueue<Integer> minHeap;
    PriorityQueue<Integer> maxHeap;

    public Find_Median_from_Data_Stream() {
        minHeap = new PriorityQueue<>();
        maxHeap = new PriorityQueue<>(Collections.reverseOrder());
    }

    public void addNum(int num) {

        if(minHeap.isEmpty() && maxHeap.isEmpty()){
            maxHeap.add(num);
        }

        else if(num < maxHeap.peek()){
            maxHeap.add(num);
        }
        else {
            minHeap.add(num);
        }

        if(minHeap.size() - maxHeap.size() > 1){
            maxHeap.add(minHeap.poll());
        }
        else if(maxHeap.size() - minHeap.size() > 1){
            minHeap.add(maxHeap.poll());
        }
    }

    public double findMedian() {

        if(minHeap.size() == maxHeap.size()){
            return (minHeap.peek() + maxHeap.peek()) / 2.0;
        }

        else if(minHeap.size() > maxHeap.size()) return minHeap.peek();
        else return maxHeap.peek();
    }
}
