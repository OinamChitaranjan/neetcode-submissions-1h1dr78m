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
    public int goodNodes(TreeNode root) {
       return ifgood(Integer.MIN_VALUE,root);
    }
   int ifgood(int  max,TreeNode root){
        if(root == null) return 0;
       
       if(max<=root.val){
          max=root.val;
        return  ifgood(max,root.left)+1+
        ifgood(max,root.right);
       }
       else {
         return  ifgood(max,root.left)+
        ifgood(max,root.right);
       }
    }
}
