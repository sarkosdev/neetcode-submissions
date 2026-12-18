class Solution {
    public int[] productExceptSelf(int[] nums) {
        
        // When nums[i] == 0  && zeroCount < 2                      -> result[i] = maxArrProd
        // When nums[i] == 0 || nums[i] != 0 && zeroCount > 1       -> result[i] = 0
        // When nums[i] != 0 && zeroCount != 0                      -> result[i] = 0
        // When nums[i] != 0 && zeroCount == 0                      -> result[i] = maxArrProd / nums[i]
        int maxArrProd = 1;
        int zeroCount = 0;
        int [] result = new int[nums.length];

        for(int i = 0; i < nums.length; i++) {
            if(nums[i] == 0) zeroCount++;
            else if(zeroCount > 1) {
                maxArrProd = 0;
                break;
            }
            else {
                maxArrProd = maxArrProd * nums[i];
            }
        }


        for(int i = 0; i < nums.length; i++) {
            if(zeroCount < 2 && nums[i] == 0) result[i] = maxArrProd;
            else if(nums[i] == 0 || nums[i] != 0 && zeroCount > 1) result[i] = 0;
            else if(nums[i] != 0 && zeroCount == 0) result[i] = maxArrProd / nums[i];
        }


        return result;
    }
}  
