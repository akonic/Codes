class Solution {
    public int minLights(int[] lights) {
        int maxLen = 0;
        int n = lights.length;
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                maxLen = Math.max(maxLen, i + lights[i]);
            }
            if (lights[i] == 0 && i <= maxLen && maxLen != 0) {
                lights[i] = -1;
            }
        }
        // for (int i : lights) {
        //     System.out.println(i);
        // }
        maxLen = n;
        for (int i = n - 1; i >= 0; i--) {
            if (lights[i] > 0) {
                maxLen = Math.min(maxLen, i - lights[i]);
            }

            if (lights[i] == 0 && i >= maxLen) {
                lights[i] = -1;
            }
        }
        // for (int i : lights) {
        //     System.out.println(i);
        // }
        int ans = 0;
        for (int i = 0; i < n; i++) {

            if (lights[i] == 0) {
                
                ans++;
                lights[i] = -1;
                if (i + 1 < n && lights[i + 1] == 0) {
                    lights[i + 1] = -1;
                    i++;
                    if (i + 1 < n && lights[i + 1]==0) {
                        lights[i + 1] = -1;
                        i++;
                    }
                }
            }
        //     System.out.println(i+"--");
        //     for (int j : lights) {
        //     System.out.println(j);
        // }
        }
        for (int i : lights) {
            //System.out.println(i);
        }
        return ans;
    }
}