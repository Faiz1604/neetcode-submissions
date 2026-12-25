
class Solution {
    public int longestConsecutive(int[] nums) {

            Set<Integer> st = new HashSet<>();

                    int max = 0;
                            int n = nums.length;

                                    if (n == 0) {
                                                return 0;
                                                        }

                                                                for (int i = 0; i < n; i++) {
                                                                            st.add(nums[i]);
                                                                                    }

                                                                                            for (int num : st) {

                                                                                                        if (!st.contains(num - 1)) {

                                                                                                                        int count = 1;
                                                                                                                                        int current = num;

                                                                                                                                                        while (st.contains(current + 1)) {
                                                                                                                                                                            current++;
                                                                                                                                                                                                count++;
                                                                                                                                                                                                                }

                                                                                                                                                                                                                                max = Math.max(max, count);
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                    }

                                                                                                                                                                                                                                                            return max;
                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                
