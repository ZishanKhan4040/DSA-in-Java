class Solution {
    void helper(int[] arr , int idx , List<List<Integer>> result, List<Integer> ans){
        if(idx==arr.length){ 
            result.add(new ArrayList(ans));
            return;
        }
        //include 
        ans.add(arr[idx]);
        helper(arr,idx+1,result,ans);
        ans.remove(ans.size()-1);
        helper(arr,idx+1,result,ans);
    }
    public List<List<Integer>> subsets(int[] nums) {

        List<List<Integer>> result = new ArrayList<>();
         List<Integer> list = new ArrayList<>();
        helper(nums,0,result,list);

        return result;

        
    }
}
