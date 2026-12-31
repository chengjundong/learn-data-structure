package jd.cheng.recursion;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class RecursionArraySumTest {

	public static Object[][] data() {
		return new Object[][] {
			{new int[] {1,2,3}, 6},
			{new int[] {1,2,2}, 5},
			{new int[] {3,3,3,3,3,3,3}, 21},
			{new int[] {10}, 10},
			{new int[] {}, 0},
		};
	}

	@ParameterizedTest
	@MethodSource("data")
	public void test(int[] input, int expectation) {
		assertThat(RecursionArraySum.sum(input)).isEqualTo(expectation);
	}
}
