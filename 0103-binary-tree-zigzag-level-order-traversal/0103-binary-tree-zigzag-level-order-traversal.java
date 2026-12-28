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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> ans=new ArrayList<>();
        levelOrder(root,ans,0);
        return ans;
    }
    public void levelOrder(TreeNode curr,List<List<Integer>> ans,int level){
        if(curr==null){
            return;
        }
        if(ans.size()<=level){
            ans.add(new ArrayList<>());
        }
        if(level%2==0){
            ans.get(level).add(curr.val);
        }
        if(level%2!=0){
            ans.get(level).add(0,curr.val);
        }
        levelOrder(curr.left,ans,level+1);
        levelOrder(curr.right,ans,level+1);
    }
}