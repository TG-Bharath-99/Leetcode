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
    List<Integer>ans=new ArrayList<>();
    public int kthLargestPerfectSubtree(TreeNode root, int k){
        DFS(root);
        if(ans.size()<k) return -1;
        Collections.sort(ans,Collections.reverseOrder());
        return ans.get(k-1);
    }
    int[] DFS(TreeNode root){
        if(root==null) return new int[]{-999,0};
        int []left=DFS(root.left);
        int []right=DFS(root.right);
        if(left[0]==-999 && right[0]==-999 && left[1]==right[1]){
            ans.add(left[1]+1+right[1]);
            return new int[]{-999,left[1]+1+right[1]};
        }
        return new int[]{-9,0};
    }
}