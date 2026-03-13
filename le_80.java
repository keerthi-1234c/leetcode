public class le_80 {
    public int removeDuplicates(int[] nums) {
        int j=2;
        for(int i=2;i<=nums.length-1;i++){
            if(nums[i]!=nums[j-2]){
                nums[j]=nums[i];
                j++;
            }
        }
        return j;
    }
}
