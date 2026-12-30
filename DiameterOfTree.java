class Solution {
    public int diameterOfBinaryTree(TreeNode root) {
        if(root==null) return 0;

        int option1  = diameterOfBinaryTree(root.left);
        int option2  = diameterOfBinaryTree(root.right);

        int option3 = height(root.left)-1 + 2 + height(root.right)-1;

        return Math.max(option1 , Math.max(option2,option3));


    }

    public  int height(TreeNode root){

//base case
if(root == null) return 0;

//left sub tree
int lstHeight = height(root.left);

//right sub tree
int rstHeight = height(root.right);

return Math.max(lstHeight,rstHeight)+1;  // this +1 is of the root of thhe sub tree

}



}
