class Solution {
    public List<String> summaryRanges(int[] nums) {
      List<String> list = new ArrayList<>();
      int n = nums.length ;
      if(n == 0) return list;
      int last = nums[0];
      for(int i = 1 ; i <  n ; i++){
        if(nums[i] != nums[i-1]+1){
            if(nums[i-1] == last){
                list.add(String.valueOf(last));
            }else{
                list.add(last + "->" + nums[i-1]);
            }
            last = nums[i];
        }
      }
      if(nums[n-1] != last){
        list.add(last + "->" + nums[n-1]);
      }else{
        list.add(String.valueOf(last));
      }
      return list;
    }
}