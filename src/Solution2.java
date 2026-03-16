import java.util.ArrayList;
import java.util.Arrays;
import java.util.PriorityQueue;

public class Solution2 {

    static class Solution {
        int solve(ArrayList<Integer> nums, int k) {
            PriorityQueue<Integer> queue = new PriorityQueue<>();
            for (int n : nums) {
                queue.add(n);
                if (queue.size() > k) {
                    queue.poll();
                }
            }
            return queue.peek();

        }
    }
    public static void main(String[] args){
    Solution solution=new Solution();
   System.out.println(solution.solve(new ArrayList<>(Arrays.asList(3,2,3,1,2,4,5,5,6)),4));
    }
}
