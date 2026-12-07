class Solution {
    public String findOrder(String[] words) {
        // topoSort lagega ye soochna bas mushkil
        // baaki aasan hai
        // do do karke words lo aur
        // usse edges nikalo
        // bas phir simple kahns algo lagao
        // bass
        
        // bass edges formation dekhlo -> wahi alag cheej hai

        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<26;i++){
            adj.add(new ArrayList<>());
        }

        // Store all unique characters present in the words
        // We have 26 possible lowercase English characters,
        // but we only need to process the characters that actually exist.
        boolean exists[]=new boolean[26];
        int unique=0;

        for(String word:words){
            for(int k=0;k<word.length();k++){
                int ch=word.charAt(k)-'a';
                if(exists[ch]==false){
                    exists[ch]=true;
                    unique++;
                }
            }
        }

        int i=0;
        int j=1;
        int indegree[]=new int[26];

        while(j<words.length){
            String a=words[i];
            String b=words[j];

            int ptr1=0;
            int ptr2=0;

            // Find the first position where the characters differ
            while(ptr1<a.length() && ptr2<b.length() &&
                  a.charAt(ptr1)==b.charAt(ptr2)){
                ptr1++;
                ptr2++;
            }
            
            // Question:"If one word is a prefix of the other, 
            // the shorter word must appear before the longer word."
            // Case 1: "abc", "ab"
            // Second word is a prefix of the first word.
            // This is invalid because a longer word cannot come before
            // its own prefix in dictionary order.
            if(ptr1==b.length() && ptr1<a.length()){
                return "";
            }

            // Case 2: "ab", "abc"
            // First word is a prefix of the second word.
            // This is valid, but gives us no ordering information,
            // so we do not create any edge.

            // Case 3: "abc", "abd"
            // First differing characters give us an ordering.
            // Here c comes before d, so add edge c -> d.
            if(ptr1<a.length() && ptr2<b.length()){
                int u=a.charAt(ptr1)-'a';
                int v=b.charAt(ptr2)-'a';

                adj.get(u).add(v);
                indegree[v]++;
            }

            // If both words are identical, no edge is needed either.

            i++;
            j++;
        }

        StringBuilder ans=new StringBuilder();
        Queue<Integer> q=new LinkedList<>();

        // Only consider characters that actually appear in the words.
        // Characters with indegree 0 can be placed first.
        for(i=0;i<26;i++){
            if(exists[i] && indegree[i]==0){
                q.add(i);
            }
        }

        // Kahn's Algorithm (BFS Topological Sort)
        while(!q.isEmpty()){
            int temp=q.poll();
            ans.append((char)(temp+'a'));

            for(int neigh:adj.get(temp)){
                indegree[neigh]--;
                if(indegree[neigh]==0){
                    q.offer(neigh);
                }
            }
        }

        // If we couldn't process all unique characters,
        // a cycle exists, so a valid ordering is impossible.
        if(ans.length()!=unique){
            return "";
        }

        return ans.toString();
    }
}