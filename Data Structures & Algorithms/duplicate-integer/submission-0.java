class Solution {
    public boolean hasDuplicate(int[] nums) {
        // HashMap<Integer,Integer>hm=new HashMap<>();
        // for(int i=0;i<arr.lenght-1;i++){
        //     if(hm.contain==arr[i]){
        //         hm.get()
        //     }
        // }
        for(int i=0;i<=nums.length-1;i++){
            for(int j=i+1;j<=nums.length-1;j++){
                if(nums[i]==nums[j]) return true;
            }
        }return false;
        
    }
}