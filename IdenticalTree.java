class Solution {
    public boolean isSameTree(TreeNode p, TreeNode q) {
        if(p==null && q==null) return true;
        if(p==null || q==null) return false;
boolean currentNode =false;
if(p.val==q.val) currentNode = true;

        boolean lst=isSameTree(p.left,q.left);
        boolean rst=isSameTree(p.right,q.right);

        return lst && rst && currentNode;  
    }
}
