class Solution {
    public int bulbSwitch(int n) {

        // Every bulb is toggled once for each of its factors.
        // A bulb will remain ON if it is toggled an ODD number of times.

        // For example:
        // 18 is NOT a perfect square.
        // Its factors are 1, 2, 3, 6, 9, 18 -> 6 factors (EVEN).
        // So, bulb 18 will be OFF in the end.

        // 16 is a perfect square.
        // Its factors are 1, 2, 4, 8, 16 -> 5 factors (ODD).
        // So, bulb 16 will remain ON in the end.

        // We notice that factors normally occur in pairs:
        // For example, 2 * 9 = 18.
        // But in a perfect square, the square root is paired with itself.
        // Hence, it gets counted only ONCE, giving an ODD number of factors.

        // Therefore, ONLY perfect square numbered bulbs remain ON.

        // For n = 20:
        // Perfect squares are 1, 4, 9, 16.
        // Total = 4

        // So, we just need to count perfect squares <= n.
        // This is equal to floor(sqrt(n)).

        return (int) Math.sqrt(n);
    }
}