class Solution {

    public int leftHeight(TreeNode root){
        if(root==null) return 0;
        int height=0;

        while(root!=null) {
            height++;
            root=root.left;
        }
        return height;
    }

    public int rightHeight(TreeNode root){
        if(root==null) return 0;

        int height=0;

        while(root!=null){
            height++;
            root=root.right;
        }
        return height;
    }
    
    public int countNodes(TreeNode root) {
        if(root==null) return 0;

        if(root.left==null && root.right==null) return 1;
int lh=leftHeight(root);
int rh=rightHeight(root);

        if(lh==rh) return (1 << lh) - 1;

        int leftKaAns =  countNodes(root.left);
        int rightKaAns = countNodes(root.right);

       
        return leftKaAns+rightKaAns+1;
    }
}
