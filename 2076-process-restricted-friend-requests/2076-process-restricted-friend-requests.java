
class Solution {
    int[] parent;

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int u = requests[i][0];
            int v = requests[i][1];

            int pu = find(u);
            int pv = find(v);

            if (pu == pv) {
                result[i] = true;
                continue;
            }

            boolean valid = true;

            for (int[] r : restrictions) {
                int px = find(r[0]);
                int py = find(r[1]);

                if ((pu == px && pv == py) ||
                    (pu == py && pv == px)) {
                    valid = false;
                    break;
                }
            }

            if (valid) {
                parent[pu] = pv;
                result[i] = true;
            }
        }

        return result;
    }

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }
}
