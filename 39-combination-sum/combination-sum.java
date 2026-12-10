class Solution {
    public void helper(int[] candidates,int target,int index,List<Integer>curr,List<List<Integer>> arr){
        if(target==0){
            arr.add(new ArrayList<>(curr));
            return;

        }
        if(target<0){
            return;
        }
        for(int i=index;i<candidates.length;i++){
            if(candidates[i]>target){
                continue;
            }
            curr.add(candidates[i]);
            helper(candidates,target-candidates[i],i,curr,arr);
            curr.remove(curr.size()-1);
            
        }
        
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> arr=new ArrayList<>();
        List<Integer>curr=new ArrayList<>();
        helper(candidates,target,0,curr,arr);
        return arr;
        
        
    }
}