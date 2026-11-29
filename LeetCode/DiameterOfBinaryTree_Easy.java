// https://leetcode.com/problems/diameter-of-binary-tree/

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
    public int maxDiameter=0;
    public int diameterOfBinaryTree(TreeNode root) {
        find(root);
        return maxDiameter;
    }
    public int find(TreeNode root){
        if(root==null) return 0;
        int rootLeft=find(root.left);
        int rootRight=find(root.right);
        maxDiameter=Math.max(maxDiameter,rootLeft+rootRight);
        return 1+Math.max(rootLeft,rootRight);
    }
}
