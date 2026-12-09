import java.io.*;
import java.util.*;
class Node{
     int data;
     Node left;
     Node right;
    
    public Node(int data){
        this.data = data;
        this.left = null;
        this.right = null;
    }
}
public class Solution {
    public static void inOrder(Node root, List<Integer> nums){
        if(root == null){
            return;
        }
        inOrder(root.left, nums);
        nums.add(root.data);
        inOrder(root.right, nums);
        
    }
    
    boolean checkBST(Node root) {
        List<Integer> nums = new ArrayList<>();
        inOrder(root, nums);
        
        for (int i = 0; i < nums.size() - 1; i++) {
            if (nums.get(i) >= nums.get(i + 1)) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
    }
}
