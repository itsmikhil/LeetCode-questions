class Solution {
    // Difference array tech
    public int minLights(int[] lights) {
        int n = lights.length;
        int diff[] = new int[n];

        // Mark coverage of all existing bulbs
        for(int i=0; i<n; i++){
            if(lights[i]>0){
                int intensity = lights[i];

                int left = Math.max(0, i-intensity);
                int right = Math.min(n-1, i+intensity);

                diff[left]++;

                if(right+1<n){
                    diff[right+1]--;
                }
            }
        }

        // Find already illuminated positions
        int isLit[] = new int[n];
        int sum = 0;

        for(int i=0; i<n; i++){
            sum += diff[i];

            if(sum>0){
                isLit[i] = 1;
            }
        }

        // Greedily cover remaining unlit positions
        int count = 0;

        for(int i=0; i<n; i++){
            if(isLit[i]==0){
                // we prefer i+1 position agar waha bulb nhi hai
                // because woh i,i+1,i+2 ko light dega
                // agar woh already lit hai toh i pe he bulb laga do
                if(i+1<n){
                    isLit[i] = 1;
                    isLit[i+1] = 1;

                    if(i+2<n){
                        isLit[i+2] = 1;
                    }
                }else{
                    isLit[i] = 1;
                }

                count++;
            }
        }

        return count;
    }
}