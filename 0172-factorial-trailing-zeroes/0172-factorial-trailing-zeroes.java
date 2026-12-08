class Solution {
    public int trailingZeroes(int n) {
        // Track the total number of factors of 5 in n!.
        int zeros = 0;

        // Continue while another factor of 5 can contribute.
        while (n >= 5) {
            // Count multiples of the next power of 5.
            n /= 5;

            // Add their contribution to the trailing-zero count.
            zeros += n;
        }

        // Each factor of 5 pairs with a 2 to create one zero.
        return zeros;
    }
}
