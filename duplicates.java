import java.util.HashMap;

class Solution {
    public boolean hasDuplicate(int[] nums) {
        // create a map
        HashMap<Integer, Integer> numsMap = new HashMap<Integer, Integer>();
        // if map.has the element we're at then return true and exit early
        // if at the end of array return false
        for (int i = 0; i <= nums.length; i++) {
            if(numsMap.containsKey(nums[i]) ){
                // / this means its already been in the arr once so return true
                return true; 

            }
            else{
                numsMap.put(nums[i], 1);
            }

        }
        return false;
    }
}