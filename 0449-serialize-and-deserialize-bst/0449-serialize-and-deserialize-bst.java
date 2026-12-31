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
    public String serialize(TreeNode root) {
        StringBuilder ans=new StringBuilder();
        if(root==null){
            return ans.toString();
        }
        Queue<TreeNode> q=new LinkedList<>();
        q.offer(root);
        while(!q.isEmpty()){
            TreeNode cur=q.poll();
            if(cur==null){
                ans.append("#-");
            }
            else{
                ans.append(cur.val+"-");
                q.offer(cur.left);
                q.offer(cur.right);
            }
        }
        return ans.toString();
    }
    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        if(data==null||data.isEmpty()){
            return null;
        }
        System.out.println(data);
        Deque<TreeNode> q=new ArrayDeque<>();
        String[] values=data.split("-");
        System.out.println(Arrays.toString(values));
        TreeNode root=new TreeNode(Integer.parseInt(values[0]));
        q.offer(root);
        int i=1;
        while(!q.isEmpty()&&i<values.length){
            TreeNode curr=q.poll();
            if(!values[i].equals("#")){
                curr.left=new TreeNode(Integer.parseInt(values[i]));
                q.offer(curr.left);
            }
            i++;
            if(i<values.length&&!values[i].equals("#")){
                curr.right=new TreeNode(Integer.parseInt(values[i]));
                q.offer(curr.right);
            }
            i++;
        }
        return root;
    }
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// String tree = ser.serialize(root);
// TreeNode ans = deser.deserialize(tree);
// return ans;