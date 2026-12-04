import java.util.* ;
import java.io.*; 
public class Solution {
    public static int countStories(int x, int y, int z) {
        // Simulate buying stories
        // every x stories told(including the free ones), gives one free story
        // the free story also counts for next offer so mark count to 1
        int totalstories=0;
        int count=0;
        while(z>=y){
            z-=y;
            totalstories++;
            count++;
            if(count==x){
                totalstories++;
                count=1;
            }
        }
        return totalstories;
    }
}
