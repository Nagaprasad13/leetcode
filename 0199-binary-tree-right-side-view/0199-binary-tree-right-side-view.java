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
class Solution {
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> ans=new ArrayList<>();
        if(root==null){
            return ans;
        }
        Deque<TreeNode> q=new ArrayDeque<>();
        q.offer(root);
        while(!q.isEmpty()){
            int n=q.size();
            ArrayList<Integer> inside=new ArrayList<>();
            for(int i=0;i<n;i++){
                TreeNode curr=q.poll();
                inside.add(curr.val);
                if(curr.right!=null){
                    q.offer(curr.right);
                }
                if(curr.left!=null){
                    q.offer(curr.left);
                }
            }
            ans.add(inside.get(0));
        }
        return ans;
    }
}