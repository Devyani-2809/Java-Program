class Solution {
    public int maxLength(int[] nums) {
        int max = 0;

        for (int i = 0; i < nums.length; i++) {
            long product = 1;

            for (int j = i; j < nums.length; j++) {
                product *= nums[j];

                long gcd = 0;
                long lcm = 1;

                for (int k = i; k <= j; k++) {
                    gcd = gcd(gcd, nums[k]);
                    lcm = (lcm * nums[k]) / gcd(lcm, nums[k]);
                }

                if (product == gcd * lcm) {
                    max = Math.max(max, j - i + 1);
                }
            }
        }

        return max;
    }

    public long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}
