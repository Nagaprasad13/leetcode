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
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> ans=new ArrayList<>();
        if(root==null){
            return ans;
        }
        Deque<TreeNode> q=new ArrayDeque<>();
        q.offer(root);
        while(!q.isEmpty()){
            List<Integer> inside=new ArrayList<>();
            Deque<TreeNode> tmp=new ArrayDeque<>();
            while(!q.isEmpty()){
                TreeNode curr=q.poll();
                inside.add(curr.val);
                if(curr.left!=null){
                    tmp.offer(curr.left);
                }
                if(curr.right!=null){
                    tmp.offer(curr.right);
                }
            }
            while(!tmp.isEmpty()){
                q.offer(tmp.poll());
            }
            ans.add(inside);
        }
        return ans;
    }
}