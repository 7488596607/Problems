
class Solution {
    public int[] beautifulArray(int n) {
        int[] res = {1};

        while (res.length < n) {
            int[] temp = new int[Math.min(n, res.length * 2)];
            int index = 0;

            for (int x : res) {
                int odd = 2 * x - 1;
                if (odd <= n) {
                    temp[index++] = odd;
                }
            }


            for (int x : res) {
                int even = 2 * x;
                if (even <= n) {
                    temp[index++] = even;
                }
            }

            res = java.util.Arrays.copyOf(temp, index);
        }

        return res;
    }
}
