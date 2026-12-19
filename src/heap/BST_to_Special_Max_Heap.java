package heap;

import java.util.ArrayList;

class Node{
    int data;
    Node left;
    Node right;
    Node(int data){
        this.data = data;
        left=null;
        right=null;
    }
}
public class BST_to_Special_Max_Heap {
    static int idx;
    public static void convertToMaxHeap(Node root) {

        idx = 0;
        ArrayList<Integer> list = new ArrayList<>();

        inOrder(root, list);

        PostOrder(root, list);
    }

    private static void PostOrder(Node root, ArrayList<Integer> list) {

        PostOrder(root.left, list);
        PostOrder(root.right, list);
        root.data = list.get(idx++);
    }

    private static void inOrder(Node root, ArrayList<Integer> list) {

        inOrder(root.left, list);
        list.add(root.data);
        inOrder(root.right, list);

    }
}
