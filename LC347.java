
class Solution {
    class node{
        int el,freq;
        node(int el,int freq){
            this.el=el;
            this.freq=freq;
        }
    }

    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map=new HashMap<>();

        // Calculate frequency of each element
        for(int num:nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }

        // Min Heap based on frequency
        PriorityQueue<node> q=new PriorityQueue<>((a,b)->a.freq-b.freq);

        // Add each unique element and maintain only K elements
        for(int key:map.keySet()){
            q.add(new node(key,map.get(key)));

            if(q.size()>k){
                q.remove();
            }
        }

        int arr[]=new int[k];
        int idx=0;

        // Extract the K most frequent elements
        while(!q.isEmpty()){
            arr[idx]=q.remove().el;
            idx++;
        }

        return arr;
    }
}


class Solution {

    // o(n)
    
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map=new HashMap<>();

        // Calculate frequency of each element
        for(int num:nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }

        // Index represents frequency
        // Each bucket stores elements having that frequency
        ArrayList<ArrayList<Integer>> freqBuckets=new ArrayList<>();

        for(int i=0;i<=nums.length;i++){
            freqBuckets.add(new ArrayList<>());
        }

        for(Map.Entry<Integer,Integer> entry:map.entrySet()){
            int el=entry.getKey();
            int freq=entry.getValue();

            freqBuckets.get(freq).add(el);
        }

        // Traverse from highest frequency to lowest
        int arr[]=new int[k];
        int idx=0;

        for(int i=freqBuckets.size()-1;i>=0 && idx<k;i--){
            for(int el:freqBuckets.get(i)){
                arr[idx]=el;
                idx++;

                if(idx==k){
                    break;
                }
            }
        }

        return arr;
    }
}