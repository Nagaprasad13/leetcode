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
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        StringBuilder hash1=new StringBuilder();
        StringBuilder hash2=new StringBuilder();
        preorder(root,hash1);
        preorder(subRoot,hash2);
        String s1=hash1.toString();//creating hash for main root
        String s2=hash2.toString();//creating hash for the subroot
        //System.out.println(s1);
        //System.out.println(s2);
        if(s1.length()<s2.length()){
            return false;
        }
        for(int i=0;i<=s1.length()-s2.length();i++){
            if(s1.substring(i,i+s2.length()).equals(s2)){//compare the hash
                return true;
            }
        }
        return false;
    }
    public void preorder(TreeNode curr,StringBuilder ans){
        if(curr==null){
            ans.append("-#");//dilimter in front 
            return ;
        }
        ans.append("-"+curr.val);
        preorder(curr.left,ans);
        preorder(curr.right,ans);
    }
}