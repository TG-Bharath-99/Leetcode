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
    Map<TreeNode,TreeNode>map=new HashMap<>();
    public int amountOfTime(TreeNode root, int start){
        if(root==null) return 0;
        int ans=-1;
        TreeNode target=findRoot(root,start);
        Queue<TreeNode>q=new LinkedList<>();
        Set<TreeNode>visited=new HashSet<>();
        inorder(root,null);
        q.offer(target);
        visited.add(target);
        while(!q.isEmpty()){
            int size=q.size();
            for(int i=0;i<size;i++){
                TreeNode temp=q.poll();
                if(temp.left!=null && !visited.contains(temp.left)){
                    q.offer(temp.left);
                    visited.add(temp.left);
                }
                if(temp.right!=null && !visited.contains(temp.right)){
                    q.offer(temp.right);
                    visited.add(temp.right);
                }
                if(map.get(temp)!=null && !visited.contains(map.get(temp))){
                    q.offer(map.get(temp));
                    visited.add(map.get(temp));
                }
            }
            ans++;
        }
        return ans;
    }
    void inorder(TreeNode root,TreeNode par){
        if(root==null) return;
        map.put(root,par);
        inorder(root.left,root);
        inorder(root.right,root);
    }
    TreeNode findRoot(TreeNode root,int start){
        if(root==null) return null;
        if(root.val==start) return root;
        TreeNode left=findRoot(root.left,start);
        TreeNode right=findRoot(root.right,start);
        if(left!=null) return left;
        return right;
    }
}