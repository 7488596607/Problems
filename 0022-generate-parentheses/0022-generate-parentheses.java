
import java.util.*;

class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        generate("", 0, 0, n, result);
        return result;
    }

    public void generate(String current, int open, int close,
                         int n, List<String> result) {

        // If the string contains all 2*n brackets
        if (current.length() == 2 * n) {
            result.add(current);
            return;
        }

        // Add an opening bracket if available
        if (open < n) {
            generate(current + "(", open + 1, close, n, result);
        }

        // Add a closing bracket only if it can be matched
        if (close < open) {
            generate(current + ")", open, close + 1, n, result);
        }
    }
}
