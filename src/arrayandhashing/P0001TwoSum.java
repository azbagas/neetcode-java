package arrayandhashing;

public class P0001TwoSum {

    public int[] twoSum(int[] nums, int target) {
        int[] result = new int[2];

        for (int i = 0; i < nums.length; i++) {
            int checkNum = target - nums[i];

            for (int j = i + 1; j < nums.length; j++) {
                if (nums[j] == checkNum) {
                    result[0] = i;
                    result[1] = j;
                    return result;
                }
            }
        }

        return result;
    }

    // Local test runner
    public static void main(String[] args) {
        P0001TwoSum solution = new P0001TwoSum();
        
        int[] nums = {2, 7, 11, 15};
        int[] result = solution.twoSum(nums, 9);
        
        System.out.println(result);
    }
}
