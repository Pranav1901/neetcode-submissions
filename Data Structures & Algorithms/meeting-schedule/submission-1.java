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
        Collections.sort(intervals, (a,b)->Integer.compare(a.start,b.start));
        for(int i = 0; i< n;i++){
            if(i < n-1 && intervals.get(i).end > intervals.get(i+1).start)return false;
        }
        return true;
    }
}
