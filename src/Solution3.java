import java.util.ArrayList;
import java.util.Arrays;

public class Solution3 {
    public static int solve(ArrayList<String> words) {
        int n = words.size();
        int[] val = new int[n];
        int[] len = new int[n];
        for (int i = 0; i < words.size(); i++) {
            int asval = 0;
            for (char c : words.get(i).toCharArray()) {
                asval |= 1 << (c - 'a');
            }
            val[i] = asval;
            len[i] = words.get(i).length();
        }
        int max = 0;
        for (int i = 0; i < val.length; i++) {
            for (int j = i + 1; j < val.length; j++) {
                if ((val[i] & val[j]) == 0) max = Math.max(max, len[i] * len[j]);
            }
        }
        return max;
    }
    public static void main(String[] args){
        System.out.println(solve(new ArrayList<>(Arrays.asList("abcw","baz","foo","bar","xtfn","abcdef"))));
    }
}