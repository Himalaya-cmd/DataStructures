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
    boolean find = false;
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        return find(root,subRoot,false);
    }
    boolean find(TreeNode root, TreeNode subRoot, boolean fi){
        if(root==null && subRoot==null)return true;
        if(root==null || subRoot==null)return false;
        if(fi){
            if(root.val!=subRoot.val)return false;
            boolean left = find(root.left,subRoot.left,true);
            boolean right = find(root.right,subRoot.right,true);
            return left && right;
        }
        if(root.val == subRoot.val){
            if(find(root, subRoot, true)) return true;
        }
        return find(root.left,subRoot,false) || find(root.right,subRoot,false);
    }
}