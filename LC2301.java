class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        // I was thinking recursionn
        // but its simple sliding window
        HashMap<Character,HashSet<Character>> map=new HashMap<>();
        for(char edge[]:mappings){
            char old=edge[0];
            char neww=edge[1];
            if(map.containsKey(old)){
                map.get(old).add(neww);
            }else{
                map.put(old,new HashSet<>());
                map.get(old).add(neww);
            }
        }
        int subStringSize=sub.length();
        for(int i=0;i<=s.length()-subStringSize;i++){
            int j=0;
            for(j=0;j<subStringSize;j++){
                char a=s.charAt(i+j);
                char b=sub.charAt(j);
                if(a==b || (map.containsKey(b) && map.get(b).contains(a))){
                    continue;
                }else{
                    break;
                }
            }
            if(j==subStringSize){
                return true;
            }
        }
        return false;
    }
}