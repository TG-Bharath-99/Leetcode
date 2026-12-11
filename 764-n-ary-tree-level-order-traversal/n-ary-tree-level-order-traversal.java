/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> children;

    public Node() {}

    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, List<Node> _children) {
        val = _val;
        children = _children;
    }
};
*/

class Solution{
    public List<List<Integer>> levelOrder(Node root){
        List<List<Integer>>ans=new ArrayList<>();
        if(root==null) return ans;
        Queue<Node>q=new LinkedList<>();
        q.offer(root);
        List<Integer>temp=new ArrayList<>();
        temp.add(root.val);
        ans.add(temp);
        while(!q.isEmpty()){
            int size=q.size();
            temp=new ArrayList<>();
            for(int i=0;i<size;i++){
                Node curr=q.poll();
                for(Node t : curr.children){
                    temp.add(t.val);
                    q.offer(t);
                }
            }
            if(!temp.isEmpty()) ans.add(temp);
        }
        return ans;
    }
}