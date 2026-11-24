class Solution {

    public int maxLength(int[] nums) {

        int n = nums.length;
        int len = 0;

        for (int i = 0; i < n; i++) {

            long gcd = nums[i];
            long lcm = nums[i];
            long product = 1;

            for (int j = i; j < n; j++) {

                gcd = gcd(gcd, nums[j]);
                lcm = lcm(lcm, nums[j]);
                product *= nums[j];

                if (product == gcd * lcm) {
                    len = Math.max(len, j - i + 1);
                }
            }
        }

        return len;
    }

    public long gcd(long a, long b) {

        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }

    public long lcm(long a, long b) {
        return (a / gcd(a, b)) * b;
    }
}