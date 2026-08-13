import java.util.*;
class Solution {
    public static int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer>map=new HashMap();
        int arr[]=new int[2];
        for(int i=0;i<nums.length;i++){
            int required=target-nums[i];
            if(map.containsKey(required)){
                arr[0]=map.get(required);
                arr[1]=i;
                }else{
                map.put(nums[i],i);
            }
        }
        return arr;
    }
    public static void main(String[] args){
        int nums[]={2,7,11,15};
        int target=15;
        twoSum(nums,target);
    }
}
