/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Codec {

    // Encodes a tree to a single string.
    void sDFS(TreeNode root,StringBuilder sb){
        if(root==null){
            sb.append("n").append(",");
            return;
        }
        sb.append(root.val).append(",");
        sDFS(root.left,sb);
        sDFS(root.right,sb);
    }
    public String serialize(TreeNode root) {
        StringBuilder sb=new StringBuilder();
        sDFS(root,sb);
        return sb.toString();
    }

    // Decodes your encoded data to tree.
    int i=0;
    TreeNode dDFS(String s){
        if(i>=s.length()) return null;
        if(s.charAt(i)=='n'){
            i+=2;
            return null;
        }
        int start=i;
        while(i<s.length() && s.charAt(i)!=',') i++;
        int val=Integer.parseInt(s.substring(start,i));
        i++;
        TreeNode root=new TreeNode(val);
        root.left=dDFS(s);
        root.right=dDFS(s);
        return root;
    }
    public TreeNode deserialize(String data) {
        return dDFS(data);
    }
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));