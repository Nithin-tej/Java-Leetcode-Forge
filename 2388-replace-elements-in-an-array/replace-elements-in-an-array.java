class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> pos = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            pos.put(nums[i], i);
        }

        for (int[] op : operations) {
            int oldVal = op[0];
            int newVal = op[1];
            int index = pos.get(oldVal);

            nums[index] = newVal;
            pos.remove(oldVal);
            pos.put(newVal, index);
        }

        return nums;
    }
}