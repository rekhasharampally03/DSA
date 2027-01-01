class Solution {
    public int[] searchRange(int[] nums, int target) {
        int[] arr=new int[2];
        int l=0;
        int high=nums.length-1;
        int first=-1;
        int second=-1;
        while(l<=high){
            int mid=(high+l)/2;
            if(nums[mid]==target){
                first=mid;
                high=mid-1;
            }else if(nums[mid]>target){
                high=mid-1;
            }else{
                l=mid+1;
            }
        }
        l=0;
        high=nums.length-1;
        if(first!=-1){
            while(l<=high){
            int mid=(l+high)/2;
            if(nums[mid]==target){
                second=mid;
                l=mid+1;
            }else if(nums[mid]>target){
                high=mid-1;
            }else{
                l=mid+1;
            }
        }

        }
        
        arr[0]=first;
        arr[1]=second;
        return arr;
        
    }
}