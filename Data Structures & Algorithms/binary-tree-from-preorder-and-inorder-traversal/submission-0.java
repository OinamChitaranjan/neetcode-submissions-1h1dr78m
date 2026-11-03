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
    int p[];
    int in[];
     int  ln;
     int  t =0;
    public TreeNode buildTree(int[] preorder, int[] inorder) {      ln= preorder.length-1;
           p = preorder;
    in = inorder;
    return Treebrake(0,ln);

        
    }

   TreeNode Treebrake(int l, int  r ){
    int  mid =-1 ;
    for(int i=l;i<=r;i++){
     if(in[i]==p[t]){
        mid =i;
        break;
     }
    }
     t=  t+1;
     if(mid== -1  ){
        return  null;
     }
     TreeNode  tree = new  TreeNode (in[mid]);
     if(mid-1>=l)
     tree.left = Treebrake( l , mid-1);
      if(mid+1<=r)
     tree.right = Treebrake( mid+1 , r);
     return tree;

   }
}
