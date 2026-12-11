/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution{
    long min=Long.MAX_VALUE;
    long second_min=Long.MAX_VALUE;
    public int findSecondMinimumValue(TreeNode root){
        DFS(root);
        int ans=(int)second_min;
        return ans;
    }
    void DFS(TreeNode root){
        if(root==null) return;
        if(root.val<min){
            second_min=min;
            min=root.val;
        }
        else if(root.val<second_min && root.val>min){
            second_min=root.val;
        }
        DFS(root.left);
        DFS(root.right);
    }
}