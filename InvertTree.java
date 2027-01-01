class Solution {
    public TreeNode invertTree(TreeNode root) {
        if(root==null) return root;


        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);

        while(!q.isEmpty()){
           
            
                TreeNode front = q.poll();

                TreeNode temp=front.left;
                front.left=front.right;
                front.right=temp;


                if(front.left!=null) q.offer(front.left);
                if(front.right!=null) q.offer(front.right);

       
        }
        return root;

    }
}
