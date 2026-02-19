import java.util.HashSet;
import java.util.Set;

public class Solution {
    public boolean containsDuplicate(int[] nums)
    {
        Set<Integer> entry = new HashSet<>();
        for(int i = 0; i< nums.length; i++){
if(entry.contains(nums[1])) {
return true;
    } entry.add(nums[1]);
}
return false;
}
}


