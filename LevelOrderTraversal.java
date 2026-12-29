class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();

        if(root==null) return result;

        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);


        ArrayList<Integer> al = new ArrayList<>();

        while(!q.isEmpty()){
            int size = q.size();
            

           for(int i=0;i<size;i++){
                 TreeNode front = q.poll();
            
                 al.add(front.val);
                if(front.left!=null) q.offer(front.left);
                if(front.right!=null) q.offer(front.right);
           }

           result.add(al);
           al=new ArrayList<>();
           }
    return result;
    }
}
