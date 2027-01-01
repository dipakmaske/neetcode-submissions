class Solution {

    int preIndex = 0;
    HashMap<Integer, Integer> hm = new HashMap<>();

    public TreeNode buildTree(int[] preorder, int[] inorder) {

        preIndex = 0;
        hm.clear();

        for (int i = 0; i < inorder.length; i++) {
            hm.put(inorder[i], i);
        }

        return build(preorder, 0, inorder.length - 1);
    }

    public TreeNode build(int[] preorder, int left, int right) {

        if (left > right) {
            return null;
        }

        int value = preorder[preIndex++];
        TreeNode root = new TreeNode(value);

        int mid = hm.get(value);

        root.left = build(preorder, left, mid - 1);
        root.right = build(preorder, mid + 1, right);

        return root;
    }
}