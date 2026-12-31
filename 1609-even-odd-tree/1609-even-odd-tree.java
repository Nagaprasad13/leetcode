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
    public boolean isEvenOddTree(TreeNode root) {
        Deque<TreeNode> q=new ArrayDeque<>();
        q.offer(root);
        List<List<Integer>> ans=new ArrayList<>();
        while(!q.isEmpty()){
            int n=q.size();
            List<Integer> inside=new ArrayList<>();
            for(int i=0;i<n;i++){
                TreeNode curr=q.poll();
                inside.add(curr.val);
                if(curr.left!=null){
                    q.offer(curr.left);
                }
                if(curr.right!=null){
                    q.offer(curr.right);
                }
            }
            ans.add(inside);
        }
        System.out.println(ans);
        for(int i=0;i<ans.size();i++){
            if(i%2==0){
                int prev=ans.get(i).get(0);
                if(prev%2==0){
                    return false;
                }
                for(int j=1;j<ans.get(i).size();j++){
                    int val=ans.get(i).get(j);
                    if(val%2==0){
                        return false;
                    }
                    if(val<=prev){
                        return false;
                    }
                    prev=val;
                }
            }
            else{
                int prev=ans.get(i).get(0);
                if(prev%2!=0){
                    return false;
                }
                for(int j=1;j<ans.get(i).size();j++){
                    int val=ans.get(i).get(j);
                    if(val%2!=0){
                        return false;
                    }
                    if(val>=prev){
                        return false;
                    }
                    prev=val;
                }
            }
        }
        return true;
    }
}