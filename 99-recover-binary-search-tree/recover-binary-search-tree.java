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
    TreeNode frst;
    TreeNode scnd;
    TreeNode prv;
    public void recoverTree(TreeNode root) {
      inorder(root);
      int temp=frst.val;
      frst.val=scnd.val;
      scnd.val=temp;  
    }
    public void inorder(TreeNode curr)
    {
        if(curr==null)
        {
            return;
        }
        inorder(curr.left);
        if(prv!=null && prv.val>curr.val)
        {
            if(frst==null)
            {
                frst=prv;
            }
            scnd=curr;
        }
        prv=curr;
        inorder(curr.right);
    }
}