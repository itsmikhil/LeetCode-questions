class Solution {
    class node{
        char ch;
        int occ;
        node(char ch,int occ){
            this.ch=ch;
            this.occ=occ;
        }
    }
    public int minDeletion(String s, int k) {
        PriorityQueue<node> q=new PriorityQueue<>((a,b)->{
            return a.occ-b.occ;
        });

        int freq[]=new int[26];
        
        for(char ch:s.toCharArray()){
            freq[ch-'a']++;
        }

        for(int i=0;i<26;i++){
            if(freq[i]!=0){
                q.offer(new node((char)('a'+i),freq[i]));
            }
        }

        int count=0;
        while(q.size()>k){
            node temp=q.poll();
            count+=temp.occ;
        }
        
        return count;
    }
}class Solution {
    class node{
        char ch;
        int occ;
        node(char ch,int occ){
            this.ch=ch;
            this.occ=occ;
        }
    }
    public int minDeletion(String s, int k) {
        PriorityQueue<node> q=new PriorityQueue<>((a,b)->{
            return a.occ-b.occ;
        });

        int freq[]=new int[26];
        
        for(char ch:s.toCharArray()){
            freq[ch-'a']++;
        }

        for(int i=0;i<26;i++){
            if(freq[i]!=0){
                q.offer(new node((char)('a'+i),freq[i]));
            }
        }

        int count=0;
        while(q.size()>k){
            node temp=q.poll();
            count+=temp.occ;
        }
        
        return count;
    }
}