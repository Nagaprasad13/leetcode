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
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> ans=new ArrayList<>();
        if(root==null){
            return ans;
        }
        TreeNode curr=root;
        Stack<TreeNode> st=new Stack<>();
        while(!st.isEmpty()||curr!=null){
            while(curr!=null){
                st.push(curr);
                curr=curr.left;
            }
            curr=st.pop();//not null because it is already checked previously
            ans.add(curr.val);
            curr=curr.right;//this is checked whether it is null or not in next iteration..
        }
        return ans;
    }
}