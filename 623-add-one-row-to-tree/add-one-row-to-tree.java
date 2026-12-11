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
    public TreeNode addOneRow(TreeNode root, int val, int depth){
        if(depth==1){
            TreeNode ans=new TreeNode(val);
            ans.left=root;
            return ans;
        }
        Queue<TreeNode>q=new LinkedList<>();
        q.offer(root);
        int h=0;
        depth--;
        while(!q.isEmpty()){
            depth--;
            int size=q.size();
            if(depth==0){
                int nodes=size*2;
                for(int i=0;i<size;i++){
                    TreeNode temp=q.poll();
                    TreeNode left=temp.left;
                    TreeNode right=temp.right;
                    TreeNode l=new TreeNode(val);
                    TreeNode r=new TreeNode(val);
                    l.left=left;
                    r.right=right;
                    temp.left=l;
                    temp.right=r;
                }
                return root;
            }
            for(int i=0;i<size;i++){
                TreeNode curr=q.poll();
                if(curr.left!=null) q.offer(curr.left);
                if(curr.right!=null) q.offer(curr.right);
            }
            h++;
        }
        return null;
    }
}