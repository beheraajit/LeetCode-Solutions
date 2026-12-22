
class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        int distinct = 0;

        for (int f : freq) {
            if (f > 0) {
                distinct++;
            }
        }

        if (distinct <= k) {
            return 0;
        }

        int[] arr = new int[distinct];
        int index = 0;

        for (int f : freq) {
            if (f > 0) {
                arr[index++] = f;
            }
        }

        java.util.Arrays.sort(arr);

        int ans = 0;

        for (int i = 0; i < distinct - k; i++) {
            ans += arr[i];
        }

        return ans;
    }
}
