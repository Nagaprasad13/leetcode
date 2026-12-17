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
    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> ans=new ArrayList<>();
        traversal(ans,root);
        return ans;
    }
    public static void traversal(List<Integer> ans,TreeNode curr){
        if(curr==null){
            return;
        }
        traversal(ans,curr.left);
        traversal(ans,curr.right);
        ans.add(curr.val);
    }
}