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
     class Pair{

int diameter;
int height;

Pair(int diameter , int height){
this.diameter = diameter;
this.height = height;
}

}

public  Pair solve(TreeNode root){

if(root==null)
     return new Pair(0,0);

if(root.left==null && root.right==null)
    return new Pair(0,1);

//Bottom up approach
Pair leftKaAns = solve(root.left);
Pair rightKaAns = solve(root.right);

int option1 = leftKaAns.diameter;
int option2 = rightKaAns.diameter;

//option 3 ko ready kar lete hain
int leftKiHeight = leftKaAns.height;
int rightKiHeight = rightKaAns.height;

int option3 = leftKiHeight-1 + 2 + rightKiHeight-1;
 
int finalAns = Math.max(option1,Math.max(option2,option3)); 

return new Pair(finalAns , Math.max(leftKiHeight,rightKiHeight)+1);




}

    public int diameterOfBinaryTree(TreeNode root) {
     Pair p = solve(root);
     return p.diameter;
    }
}
