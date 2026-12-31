package jd.cheng.leetcode.offer;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class Solution03 {

	public int findRepeatNumber(int[] nums) {
		
		int [] arr = new int[nums.length];
		
		for(int n : nums) {
			if(arr[n] == 1) {
				return n;
			} else {
				arr[n] = 1;
			}
		}
		
		return -1;
    }
	
	@Test
	public void test() throws Exception {
		assertEquals(2, findRepeatNumber(new int[] {2,3,1,0,2,5,3}));
	}
}
