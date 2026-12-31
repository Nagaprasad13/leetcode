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
    int ans=0;
    public int findBottomLeftValue(TreeNode root) {
        Queue<TreeNode> q=new LinkedList<>();
        q.offer(root);
        int ans=root.val;
        while(!q.isEmpty()){
            TreeNode cur=q.poll();
            if(cur.right!=null){
                q.offer(cur.right);
                 ans=cur.right.val;
            }
            if(cur.left!=null){
                q.offer(cur.left);
                ans=cur.left.val;
            }
        }
        return ans;
    }
    
}