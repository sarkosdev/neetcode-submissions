class Solution {
    public int[] productExceptSelf(int[] nums) {
        
        int [] result = new int [nums.length];
        
        // Read product from left to right
        int [] lRead = new int [nums.length];

        // Read product from right to left
        int [] rRead = new int [nums.length];

        int product = 1;

        // Iteraction from left to right
        for(int i = 0; i < nums.length; i++) {
            if(i == 0) lRead[i] = 1;
            else {
                product = product * nums[i - 1];
                lRead[i] = product;
            }
        }

        product = 1;

        // Iteraction from right to left
        for(int i = nums.length - 1; i >= 0; i--) {
            if(i == nums.length - 1){
                rRead[i] = 1;
            } 
            else {
                product = product * nums[i + 1];
                rRead[i] = product;
            }
        }

        for(int i = 0; i < nums.length; i++) {
            result[i] = lRead[i] * rRead[i];
        }

        return result;
    }
}  
