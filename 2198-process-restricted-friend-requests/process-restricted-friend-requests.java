class Solution {

    int[] parent;

    // Find the representative of a group
    int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    // Merge two groups
    void union(int a, int b) {
        int pa = find(a);
        int pb = find(b);

        if (pa != pb) {
            parent[pa] = pb;
        }
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];

        // Initially, every person is in their own group
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int u = requests[i][0];
            int v = requests[i][1];

            int pu = find(u);
            int pv = find(v);

            // Already in the same group
            if (pu == pv) {
                result[i] = true;
                continue;
            }

            boolean allowed = true;

            // Check whether merging violates any restriction
            for (int[] restriction : restrictions) {
                int x = find(restriction[0]);
                int y = find(restriction[1]);

                if ((x == pu && y == pv) || (x == pv && y == pu)) {
                    allowed = false;
                    break;
                }
            }

            if (allowed) {
                union(pu, pv);
                result[i] = true;
            } else {
                result[i] = false;
            }
        }

        return result;
    }
}