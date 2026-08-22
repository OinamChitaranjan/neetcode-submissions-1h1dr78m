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
    int l =0;
    int c = 0;
    public int kthSmallest(TreeNode root, int k) {
    l = k;
  return   trevers(root);
       
    }
   int trevers(TreeNode root){
    int n =-99999;
    if(root.left != null && n== -99999){
    n=  trevers(root.left);
    }
    if(c<l){
   if(c+1==l) n =root.val;
    c++;
    }
     if(root.right != null  && n== -99999){
    n=  trevers(root.right);
    }

   return n;

    }
}
