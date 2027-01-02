class Solution {
    public int matrixSum(int[][] nums) {

        int rows = nums.length;
        int cols = nums[0].length;
        for (int[] row : nums) {
            Arrays.sort(row);
        }

        int score = 0;
        for (int i = 0; i < cols; i++) {
            int max = 0;
            for (int j = 0; j < rows; j++) {
                max = Math.max(max, nums[j][i]);
            }
            score += max;
        }
        return score;
    }
}
