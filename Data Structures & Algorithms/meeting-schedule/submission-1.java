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
        Collections.sort(intervals, new Comparator<Interval>(){
            public int compare(Interval a, Interval b) {
                return a.start>b.start? 1:(a.end>b.end?1:-1);
            }
        });
        /*for(int i=0; i<intervals.size(); i++) {
            Interval x = intervals.get(i);
            System.out.println(x.start + " " + x.end);
        }
        return true;*/
        for(int i=1; i<intervals.size(); i++) {
            Interval a = intervals.get(i-1);
            Interval b = intervals.get(i);
            if (b.start<a.end) {
                return false;
            }
        }
        return true;
    }
}
