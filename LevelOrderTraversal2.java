class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();

        if(root==null) return result;

        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        q.offer(null);

        ArrayList<Integer> al = new ArrayList<>();

        while(!q.isEmpty()){
            TreeNode front = q.poll();

            if(front==null){
                result.add(al);
                 al = new ArrayList<>();

                if(!q.isEmpty()){
                    q.offer(null);
                }
            }
            else{
                al.add(front.val);
                if(front.left!=null) q.offer(front.left);
                if(front.right!=null) q.offer(front.right);
                
            }
        }
        return result;
    }
}
