package ms;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/**
 * Given an array nums, for every element find the next smaller element to the right. 
 * If no such element exists, return -1 for that element.
 * 
 * Input:  [4, 2, 1, 5, 3]
 * Output: [2, 1, -1, 3, -1]
 * 
 *
 */
public class NextSmaller {
	
	public static void main(String[] args) {
		
		int arr[] = {1,2,1,2,1};
		
		int answer[] = bruteForce(arr);	
		System.out.println("Brute force : "+Arrays.toString(answer));
		
		answer = nextSmaller(arr);
		System.out.println("Next smaller using monotonic stack : "+Arrays.toString(answer));	
		
	}
	
	public static int[] bruteForce(int arr[]) {
		
		int answer[] = new int[arr.length];
		Arrays.fill(answer, -1);
		
		for(int i = 0 ; i < arr.length; i++) {
			for(int j = i + 1 ; j < arr.length ; j++) {
				if(arr[i] > arr[j]) {
					answer[i] = arr[j];
					break;
				}
			}
		}
		return answer;
	}
	
	//int arr[] = {4,2,1,5,3};
	public static int[] nextSmaller(int arr[]) {
		
		int answer[] = new int[arr.length];
		Arrays.fill(answer, -1);
		
		Deque<Integer> stack  = new ArrayDeque<>();
		
		for(int i = 0 ; i < arr.length ; i ++) {
			
			while(!stack.isEmpty() && arr[stack.peek()] > arr[i]) {
				int index = stack.pop();
				answer[index] = arr[i];
			}
			stack.push(i);
		}
		
		return answer;
			
	}
	
}
