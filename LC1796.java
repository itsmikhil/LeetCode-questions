class Solution {
    public int secondHighest(String s) {
        TreeSet<Integer> set=new TreeSet<>();
        for(char ch:s.toCharArray()){
            if(ch>='0' && ch<='9'){
                set.add(ch-'0');
            }
        }
        if(set.size()<2){
            return -1;
        }
        int count=0;
        for(int num:set){
            // second larhest chaiye
            if(count==set.size()-2){
                return num;
            }
            count++;
        }
        return -1;
    }
}