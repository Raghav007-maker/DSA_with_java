package heap;

public class Is_Binary_Tree_Heap {

    static int s;
    public boolean isHeap(Node root) {
        // code here

        s = size(root);
        return solve(root) && CBT(root, 1);
    }

    public boolean CBT(Node root, int idx){

        if(root == null) return true;

        if(idx > s) return false;

        return CBT(root.left, 2 * idx) && CBT(root.right, 2 * idx + 1);
    }

    public int size(Node root){

        if(root == null) return 0;
        return 1 + size(root.left) + size(root.right);
    }

    public boolean solve(Node root){

        if(root == null) return true;

        int leftValue = (root.left != null) ? root.left.data : Integer.MIN_VALUE;
        int rightValue = (root.right != null) ? root.right.data : Integer.MIN_VALUE;

        boolean isMaxHeap = false;

        if(leftValue <= root.data && root.data >= rightValue) isMaxHeap = true;

        return solve(root.left) && solve(root.right) && isMaxHeap;
    }

}
