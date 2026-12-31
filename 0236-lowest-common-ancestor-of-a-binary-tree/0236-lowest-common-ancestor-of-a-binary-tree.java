/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    TreeNode ans=new TreeNode(0);
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        ans=null;
        LCA(root,p,q);
        return ans;
    }
    public int LCA(TreeNode curr,TreeNode p,TreeNode q){
        if(curr==null){
            return 0;
        }
        int left=LCA(curr.left,p,q);
        int right=LCA(curr.right,p,q);
        int current=0;
        if(curr.val==p.val||curr.val==q.val){
            current=1;
        }
        int cnt=current+left+right;
        if(cnt==2&&ans==null){
            ans=curr;
        }
        return cnt;
    }
}