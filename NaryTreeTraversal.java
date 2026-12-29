class Solution {
    public List<List<Integer>> levelOrder(Node root) {

        List<List<Integer>> result = new ArrayList<>();
        if(root==null) return result;

        Queue<Node> q = new LinkedList<Node>();
        q.offer(root);
        ArrayList<Integer> al = new ArrayList<>();


        while(!q.isEmpty()){
            int size = q.size();

            for(int i=0;i<size;i++){
                Node front = q.poll();
                al.add(front.val);

                for(int j=0;j<front.children.size();j++){
                    Node child = front.children.get(j);
                   // if(child!=null)
                    q.offer(child);
                } 


            }
            result.add(al);
            al=new ArrayList<>();

        } 
        return result;
        
    }
}
