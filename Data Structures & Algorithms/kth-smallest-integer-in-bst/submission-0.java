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
    List<Integer> list = new ArrayList<>();
    public int kthSmallest(TreeNode root, int k) {
        list = traversal(root);
        if(k<=list.size()){
            return list.get(k-1);
        }
        return -1;
    }
    public List<Integer> traversal(TreeNode root) {
        if (root == null) {
            return list;
        }
        traversal(root.left);
        list.add(root.val);
        traversal(root.right);
        return list;
    }
}
