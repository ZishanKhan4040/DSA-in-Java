class Solution {
    public int maxDepth(TreeNode root) {
        if(root == null) return 0;

        int lst = maxDepth(root.left) ;
        int rst = maxDepth(root.right) ;

        return Math.max(lst,rst)+1;
        
    }
}
