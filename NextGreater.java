package ms;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/**
 * Given an array nums, for every element find the next larger element to the right. 
 * If no such element exists, return -1 for that element.
 * 
 * Input:  [4, 2, 1, 5, 3]
 * Output: [5, 5, 5, -1, -1]
 * 
 *
 */
public class NextGreater {

	public static void main(String[] args) {
		
		int arr[] = {4,2,1,5,3};
		
		int answer[] = nextLarger(arr);
		
		System.out.println(Arrays.toString(answer));
	}

	//O(n)
	public static int[] nextLarger(int arr[]) {

		int answer[] = new int[arr.length];
		Arrays.fill(answer, -1);

		Deque<Integer> stack = new ArrayDeque<>();

		for (int i = 0; i < arr.length; i++) {

			while (!stack.isEmpty() && arr[stack.peek()] < arr[i]) {
				int index = stack.pop();
				answer[index] = arr[i];
			}
			stack.push(i);
		}

		return answer;
	}

}
