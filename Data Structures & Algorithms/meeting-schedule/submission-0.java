/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public boolean canAttendMeetings(List<Interval> intervals) {
        int n = intervals.size();
        int[][] intervalArray = new int[n][2];
        int ind = 0;
        for(Interval interval : intervals){
            intervalArray[ind][0] = interval.start;
            intervalArray[ind][1] = interval.end;
            ind++;
        }
        Arrays.sort(intervalArray,(a,b) -> a[0]-b[0]);
        for(int i  = 0 ; i < intervalArray.length; i++){
            if(i < n-1 && intervalArray[i][1] > intervalArray[i+1][0])return false;
        }
        return true;
    }
}
