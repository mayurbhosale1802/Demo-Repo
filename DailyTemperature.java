package ms;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/**
 * Given an array of integers temperatures represents the daily temperatures, return an array 
 * answer such that answer[i] is the number of days you have to wait after the ith day to get 
 * a warmer temperature. 
 * If there is no future day for which this is possible, keep answer[i] == 0 instead.
 * 
 * Example 1:
 * 
 * Input: temperatures = [73,74,75,71,69,72,76,73]
 * Output: [1,1,4,2,1,1,0,0]
 * 
 * Example 2:
 * Input: temperatures = [30,40,50,60]
 * Output: [1,1,1,0]
 * 
 * Example 3:
 * Input: temperatures = [30,60,90]
 * Output: [1,1,0]
 * 
 * Constraints:
 * 
 * 1 <= temperatures.length <= 105
 * 30 <= temperatures[i] <= 100

 * 
 *
 */
public class DailyTemperature {
	
	public static void main(String[] args) {
		
		int temperatures[] = {73,74,75,71,69,72,76,73};
		//int temperatures[] = {30,40,50,60};
		
		int []warmer = bruteForce(temperatures);
		System.out.println("Using brute force : "+Arrays.toString(warmer));
		
		
		int answer[] = optimized(temperatures);
		System.out.println("Using monotonic stack : "+Arrays.toString(answer));
	}
	
	//O(n * n)
	//int temperatures[] = {73,74,75,71,69,72,76,73};
	public static int[] bruteForce(int temperatures[]) {
		
		int [] answer = new int[temperatures.length];
		for(int i = 0 ; i < temperatures.length;i++) {
			for(int j = i; j < temperatures.length;j++) {
				if(temperatures[j] > temperatures[i]) {
					answer[i] = j - i;
					break; //found answer.
				}
			}
		}
		return answer;
	}
	
	//O(n)- But see constraints...
	public static int[] optimized(int temperatures[]){
		
		Deque<Integer> stack = new ArrayDeque<>();
		int answer[] = new int[temperatures.length];
		
		for(int i = 0 ; i < temperatures.length ; i++) {
			
			while(!stack.isEmpty() && temperatures[stack.peek()] < temperatures[i]) {
				int index = stack.pop();
				answer[index] = i - index;
			}
			stack.push(i);
		}
		return answer;	
	}

}
