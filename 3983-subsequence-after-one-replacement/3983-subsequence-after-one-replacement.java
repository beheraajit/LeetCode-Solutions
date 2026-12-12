
class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int exact = 0;
        int one = 0;

        for (char c : t.toCharArray()) {
            int nextOne = one;

            if (one < n && s.charAt(one) == c) {
                nextOne = Math.max(nextOne, one + 1);
            }

            if (exact < n && s.charAt(exact) != c) {
                nextOne = Math.max(nextOne, exact + 1);
            }

            if (exact < n && s.charAt(exact) == c) {
                exact++;
            }

            one = nextOne;

            if (one == n) {
                return true;
            }
        }

        return one == n;
    }
}
