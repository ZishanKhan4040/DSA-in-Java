class Solution {
    public List<List<Integer>> levelOrderBottom(TreeNode root) {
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
       Stack<List<Integer>> stack = new Stack<>();
       for(List<Integer> list : result) stack.push(list);

       List<List<Integer>> myresult = new ArrayList<>();
       int size=stack.size();
       for(int i=0;i<size;i++) myresult.add(stack.pop());

       return myresult;

    }
}

