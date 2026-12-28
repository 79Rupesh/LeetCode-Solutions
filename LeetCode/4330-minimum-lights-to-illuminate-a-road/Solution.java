class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];
        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);
                diff[left]++;
                diff[right + 1]--;
            }
        }
        int addedBulbs = 0;
        int coverage = 0;
        int i = 0;
        
        while (i < n) {
            coverage += diff[i];
            
            if (coverage == 0) {
                // Position i is dark; place a new bulb at i + 1 to cover [i, i + 1, i + 2]
                addedBulbs++;
                
                // Update coverage as we skip i + 1 and i + 2
                if (i + 1 < n) {
                    coverage += diff[i + 1];
                }
                if (i + 2 < n) {
                    coverage += diff[i + 2];
                }
                i += 3;
            } else {
                i++;
            }
        }
        
        return addedBulbs;
    }
}
