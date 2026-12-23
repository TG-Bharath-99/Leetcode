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
    Map<Integer,Integer>map=new HashMap<>();
    public int[] findFrequentTreeSum(TreeNode root){
        DFS(root);
        int max=0;
        for(int i : map.values()){
            max=Math.max(max,i);
        }
        int len=0;
        for(int i : map.values()){
            if(i==max) len++;
        }
        int []ans=new int[len];
        int idx=0;
        for(int i : map.keySet()){
            if(map.get(i)==max){
                ans[idx++]=i;
            }
        }
        return ans;
    }
    int DFS(TreeNode root){
        if(root==null) return 0;
        int left=DFS(root.left);
        int right=DFS(root.right);
        int k=left+root.val+right;
        map.put(k,map.getOrDefault(k,0)+1);
        return k;
    }
}