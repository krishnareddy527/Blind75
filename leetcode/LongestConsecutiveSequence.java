package leetcode;

import java.util.HashSet;
import java.util.Set;

class Solution {
    public int longestConsecutive(int[] nums) {

		Set<Integer> num_set = new HashSet<>();
		for (int num : nums) {
			num_set.add(num);
		}

		int max_len = 0;
		for (int num : num_set) {
			if (!num_set.contains(num - 1)) {
				int current_len = 1;
				int temp = num;
				while (num_set.contains(temp + 1)) {
					temp = temp + 1;
					current_len = current_len + 1;
				}
				if (current_len > max_len) {
					max_len = current_len;
				}
			}
		}

		return max_len;
	}
}

public class LongestConsecutiveSequence {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums = {0,3,7,2,5,8,4,6,0,1};
        int result = solution.longestConsecutive(nums);
        System.out.println("Longest consecutive sequence length: " + result);
    }
}
