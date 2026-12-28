class Solution {
    public void moveZeroes(int[] nums) 
    {
      int left = 0;
      int right = 0;

      for(int i = 0; i < nums.length; i++)
      {
        if(nums[right]!=0)
        {
          nums[left] = nums[right];
          left++;
        }
        right++;

      }
      for(int i = left; i < nums.length; i++ )
      {
        nums[i]=0;
      }
      
    }
}

//FIRST SOLUTION 
// class Solution {
//     public void moveZeroes(int[] nums) 
//     {
//        int left = 0;

//        for (int right = 0; right < nums.length; right++)
//        {
//         if(nums[left] == 0 && nums[right]!=0)
//        {
//          int temp = nums[left];
//          nums[left] = nums[right];
//          nums[right] = temp;
//          left++;
//         }
//         if(nums[left]!=0){
//             left++;
//         }
//        }

//     }
// }