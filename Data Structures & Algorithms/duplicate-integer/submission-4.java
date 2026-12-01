class Solution {
    public boolean hasDuplicate(int[] nums) {
        int a=0;
        HashSet<Integer> set = new HashSet<>();
        for(int add:nums){
            if(set.contains(add)){
                return true;
            }
            set.add(add);
        }

        return false;
    }
}