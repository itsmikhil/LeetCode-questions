class Solution {
    public String shiftingLetters(String s, int[][] shifts) {
        // Difference Array Technique
        // algo and all mentioned in "mystuff"
        
        int n = s.length();

        int diff[] = new int[n];

        // Store the net shift using difference array
        for (int op[] : shifts) {
            int start = op[0];
            int end = op[1];
            int direction = op[2];

            int shift = direction == 1 ? 1 : -1;

            diff[start] += shift;

            // Cancel the shift after the given range
            if (end + 1 < n) {
                diff[end + 1] -= shift;
            }
        }

        int currShift = 0;
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < n; i++) {
            char curr = s.charAt(i);

            // Prefix sum gives the net shift at current index
            currShift += diff[i];

            // Normalize shift within the range [0, 25]
            int shift = ((currShift % 26) + 26) % 26;

            // Shift character and wrap around the alphabet
            // like currChar='z' + 1 -> overflow
            char shifted = (char) ('a' + (curr - 'a' + shift) % 26);

            sb.append(shifted);
        }

        return sb.toString();
    }
}