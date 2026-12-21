class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer>set=new HashSet<>();
        for(int i=0;i<=nums.length-1;i++){
            if(set.contains(nums[i])){
                return true;
            }set.add(nums[i]);
        }return false;
        // for(int i=0;i<=nums.length-1;i++){
        //     for(int j=i+1;j<=nums.length-1;j++){
        //         if(nums[i]==nums[j]) return true;
        //     }
        // }return false;
    }
}