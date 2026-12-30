class Solution {
   static  class Pair{

boolean isBalanced;
int height;

public Pair(boolean isBalanced , int height){
this.isBalanced = isBalanced;
this.height = height;
}

}

public static Pair  solve(TreeNode root){

if(root == null) 
        return new Pair(true , 0);

if(root.left==null  &&  root.right==null)
       return new Pair(true , 1);

//Bottom Up Approach PostOrder (LRN)

//LST
Pair leftKaAns = solve(root.left);

//RST
Pair rightKaAns = solve(root.right);


// Node 

boolean leftBalanceOrNot = leftKaAns.isBalanced;
boolean rightBalanceOrNot = rightKaAns.isBalanced;

int leftHeight = leftKaAns.height;
int rightHeight = rightKaAns.height;

boolean currentNodeCheck = Math.abs(leftHeight-rightHeight) <= 1;

// new Pair ka data ready kar leta hun
boolean currentSubTreeStatus =  leftBalanceOrNot && rightBalanceOrNot  && currentNodeCheck ;
int currentSubTreeHeight = Math.max(leftHeight,rightHeight)+1;



return new Pair(currentSubTreeStatus,currentSubTreeHeight);
}






    public boolean isBalanced(TreeNode root) {
       Pair p =  solve(root);
       return p.isBalanced;
    }
}
