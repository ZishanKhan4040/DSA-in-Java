class Solution {
    public List<Double> averageOfLevels(TreeNode root) {

        List<Double> result = new ArrayList<>();

        Queue<TreeNode> q =  new LinkedList<>();
        q.offer(root);

        while(!q.isEmpty()){
            int size = q.size();
            
            double sum=0;
            for(int i=0;i<size;i++){
                TreeNode front = q.poll();
                     sum+=front.val;
                if(front.left!=null) q.offer(front.left);
                if(front.right!=null) q.offer(front.right);
           

            }
            result.add(sum/size);

        }
        return result;
        
    }
}
